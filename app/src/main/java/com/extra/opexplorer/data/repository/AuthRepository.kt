package com.extra.opexplorer.data.repository

import android.util.Log
import com.extra.opexplorer.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await

class AuthRepository {

    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun signInWithGoogleCredential(
        idToken: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        try {
            val credential = GoogleAuthProvider.getCredential(idToken, null)
            val result = firebaseAuth.signInWithCredential(credential).await()

            val user = result.user ?: return onFailure("Usuario no disponible")
            val uid = user.uid
            val email = user.email ?: ""
            val name = user.displayName ?: "Sin nombre"
            val username = email.substringBefore("@")

            val userDoc = firestore.collection("users").document(uid).get().await()

            val photoUrl = user.photoUrl?.toString() ?: "https://picsum.photos/150"

            if (!userDoc.exists()) {
                val newUser = User(
                    uid = uid,
                    email = email,
                    name = name,
                    username = username,
                    photoUrl = photoUrl,
                )

                firestore.collection("users").document(uid).set(newUser).await()
                firestore.collection("usernames").document(username).set(mapOf("uid" to uid)).await()
            }

            saveFCMToken(uid)
            onSuccess()

        } catch (e: Exception) {
            onFailure(e.localizedMessage ?: "Error desconocido")
        }
    }

    private fun saveFCMToken(uid: String) {
        FirebaseMessaging.getInstance().token.addOnSuccessListener { token ->
            firestore.collection("users").document(uid)
                .update("fcmToken", token)
                .addOnSuccessListener { Log.d("AuthRepo", "Token guardado correctamente") }
                .addOnFailureListener { Log.e("AuthRepo", "Error al guardar token", it) }
        }
    }

    fun signOut() {
        firebaseAuth.signOut()
    }

    fun isLoggedIn(): Boolean {
        return firebaseAuth.currentUser != null
    }

    fun getCurrentUser(): FirebaseUser? = firebaseAuth.currentUser
}
