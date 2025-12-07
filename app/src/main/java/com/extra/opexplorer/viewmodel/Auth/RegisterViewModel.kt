package com.extra.opexplorer.viewmodel.Auth

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.extra.opexplorer.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore

class RegisterViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    val isLoading = MutableLiveData<Boolean>()
    val registerResult = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String>()

    fun register(name: String, username: String, email: String, password: String) {
        if (name.isBlank() || username.isBlank() || email.isBlank() || password.isBlank()) {
            errorMessage.value = "Todos los campos son obligatorios."
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            errorMessage.value = "Introduce un correo válido."
            return
        }

        if (password.length < 8) {
            errorMessage.value = "La contraseña debe tener al menos 8 caracteres."
            return
        }
        if (!password.any { it.isUpperCase() }) {
            errorMessage.value = "La contraseña debe tener al menos una letra mayúscula."
            return
        }

        isLoading.value = true
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user!!.uid
                createUserInFirestore(uid, name, username, email)
            }
            .addOnFailureListener {
                isLoading.value = false
                errorMessage.value = it.localizedMessage
            }
    }

    fun registerWithGoogle(idToken: String) {
        isLoading.value = true
        val credential = GoogleAuthProvider.getCredential(idToken, null)

        auth.signInWithCredential(credential).addOnSuccessListener { result ->
            val user = result.user!!
            createUserInFirestore(
                uid = user.uid,
                name = user.displayName ?: "",
                username = user.uid,
                email = user.email ?: ""
            )
        }.addOnFailureListener {
            isLoading.value = false
            errorMessage.value = it.localizedMessage
        }
    }

    private fun createUserInFirestore(uid: String, name: String, username: String, email: String) {
        val docRef = db.collection("users").document(uid)

        docRef.get().addOnSuccessListener { snapshot ->
            if (!snapshot.exists()) {
                val newUser = User(
                    username = username,
                    name = name,
                    email = email,
                    description = "",
                    photoUrl = null
                )

                docRef.set(newUser)
                    .addOnSuccessListener {
                        isLoading.value = false
                        registerResult.value = true
                    }
                    .addOnFailureListener {
                        isLoading.value = false
                        errorMessage.value = it.localizedMessage
                    }
            } else {
                isLoading.value = false
                registerResult.value = true
            }
        }
    }
}