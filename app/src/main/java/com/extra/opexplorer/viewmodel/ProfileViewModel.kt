package com.extra.opexplorer.viewmodel

import android.graphics.Bitmap
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.extra.opexplorer.data.model.User
import com.extra.opexplorer.ui.common.Utils
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ProfileViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    private val utils = Utils()

    private val _user = MutableLiveData<User>()
    val user: LiveData<User> = _user

    private val _isEditing = MutableLiveData(false)
    val isEditing: LiveData<Boolean> = _isEditing

    private val _toastMessage = MutableLiveData<String>()
    val toastMessage: LiveData<String> = _toastMessage

    private var selectedImageBitmap: Bitmap? = null
    private var clearPhotoFlag = false

    fun setSelectedImageBitmap(bitmap: Bitmap?) {
        selectedImageBitmap = bitmap
        clearPhotoFlag = false
    }

    fun clearSelectedPhoto() {
        selectedImageBitmap = null
        clearPhotoFlag = true
    }

    fun loadUserData() {
        val currentUserId = auth.currentUser?.uid ?: return
        db.collection("users").document(currentUserId).get()
            .addOnSuccessListener { snapshot ->
                if (snapshot.exists()) {
                    val user = snapshot.toObject(User::class.java)
                    user?.let {
                        if (!it.photoUrl.isNullOrEmpty()) {
                            val bitmap = utils.decodeBase64ToBitmap(it.photoUrl!!)
                            it.photoBitmap = bitmap
                        } else {
                            it.photoBitmap = null
                        }
                        _user.postValue(it)
                    }
                }
            }
    }

    fun saveProfile(name: String, username: String, description: String) {
        val currentUserId = auth.currentUser?.uid ?: return

        val updateData = hashMapOf<String, Any>(
            "name" to name,
            "username" to username,
            "description" to description
        )

        when {
            selectedImageBitmap != null -> {
                val base64Image = utils.encodeImageToBase64(selectedImageBitmap!!)
                updateData["photoUrl"] = base64Image
                clearPhotoFlag = false
            }
            clearPhotoFlag -> {
                updateData["photoUrl"] = ""
                clearPhotoFlag = false
            }
            else -> {
                val currentPhotoUrl = _user.value?.photoUrl
                if (!currentPhotoUrl.isNullOrEmpty()) {
                    updateData["photoUrl"] = currentPhotoUrl
                }
            }
        }

        db.collection("users")
            .document(currentUserId)
            .update(updateData)
            .addOnSuccessListener {
                _toastMessage.postValue("Perfil actualizado correctamente")
                loadUserData()
                setEditMode(false)
            }
            .addOnFailureListener {
                _toastMessage.postValue("Error al actualizar perfil")
            }
    }

    fun setEditMode(enabled: Boolean) {
        _isEditing.value = enabled
    }

    fun logout() {
        auth.signOut()
    }
}
