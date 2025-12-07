package com.extra.opexplorer

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.PopupMenu
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import com.extra.opexplorer.ui.common.Utils
import com.extra.opexplorer.databinding.ActivityProfileBinding
import com.extra.opexplorer.ui.auth.AuthActivity
import com.extra.opexplorer.viewmodel.ProfileViewModel
import com.google.firebase.auth.EmailAuthProvider
import com.google.firebase.auth.FirebaseAuth

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding
    private val viewModel: ProfileViewModel by viewModels()
    private val utils = Utils()

    private val imagePickLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                val bitmap = uriToBitmap(it)
                if (bitmap != null) {
                    viewModel.setSelectedImageBitmap(bitmap)
                    binding.profileImage.setImageBitmap(bitmap)
                } else {
                    Toast.makeText(this, "Error al cargar la imagen", Toast.LENGTH_SHORT).show()
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.settingsButton.setOnClickListener {
            showPopupMenu(it)
        }

        binding.profileImage.setOnClickListener {
            if (viewModel.isEditing.value == true) {
                showImageOptionsDialog()
            }
        }

        binding.btnSaveProfile.setOnClickListener {
            viewModel.saveProfile(
                name = binding.etFullName.text.toString(),
                username = binding.etUsername.text.toString(),
                description = binding.etDescription.text.toString()
            )
            Toast.makeText(this, "Perfil actualizado correctamente", Toast.LENGTH_SHORT).show()
        }

        observeViewModel()
        viewModel.loadUserData()
        viewModel.setEditMode(false)
    }

    private fun showImageOptionsDialog() {
        val options = arrayOf("Cambiar foto", "Eliminar foto", "Sin foto")

        AlertDialog.Builder(this)
            .setTitle("Opciones de foto de perfil")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> imagePickLauncher.launch("image/*")
                    1 -> Glide.with(this)
                        .asBitmap()
                        .load("https://picsum.photos/150")
                        .placeholder(R.drawable.ic_launcher_background)
                        .into(object : CustomTarget<Bitmap>() {
                            override fun onResourceReady(
                                resource: Bitmap,
                                transition: Transition<in Bitmap>?
                            ) {
                                binding.profileImage.setImageBitmap(resource)
                                viewModel.setSelectedImageBitmap(resource)
                            }

                            override fun onLoadCleared(placeholder: Drawable?) {}
                        })
                    2 -> {
                        binding.profileImage.setImageResource(R.drawable.no_pfp)
                        viewModel.clearSelectedPhoto()
                    }
                }
            }
            .show()
    }

    private fun observeViewModel() {
        viewModel.user.observe(this) { user ->
            binding.etFullName.setText(user.name)
            binding.etUsername.setText(user.username)
            binding.etDescription.setText(user.description ?: "")

            if (user.photoBitmap != null) {
                binding.profileImage.setImageBitmap(user.photoBitmap)
            } else if (user.photoUrl.isNullOrEmpty()) {
                binding.profileImage.setImageResource(R.drawable.no_pfp)
            } else {
                Glide.with(this)
                    .load(user.photoUrl)
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(binding.profileImage)
            }
        }

        viewModel.isEditing.observe(this) { isEditing ->
            binding.etFullName.isEnabled = isEditing
            binding.etUsername.isEnabled = isEditing
            binding.etDescription.isEnabled = isEditing
            binding.btnSaveProfile.visibility = if (isEditing) View.VISIBLE else View.GONE
        }
    }

    private fun showPopupMenu(view: View) {
        PopupMenu(this, view).apply {
            menuInflater.inflate(R.menu.menu_profile_settings, menu)
            setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_logout -> {
                        viewModel.logout()
                        startActivity(Intent(this@ProfileActivity, AuthActivity::class.java))
                        finish()
                        true
                    }
                    R.id.action_edit_profile -> {
                        viewModel.setEditMode(true)
                        true
                    }
                    R.id.action_change_credentials -> {
                        showChangeCredentialsDialog()
                        true
                    }

                    else -> false
                }
            }
            show()
        }
    }
    @SuppressLint("MissingInflatedId")
    private fun showChangeCredentialsDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_change_credentials, null)

        //val emailEt = dialogView.findViewById<EditText>(R.id.etNewEmail)
        val passCurrentEt = dialogView.findViewById<EditText>(R.id.etCurrentPassword)
        val passNewEt = dialogView.findViewById<EditText>(R.id.etNewPassword)

        AlertDialog.Builder(this)
            .setTitle("Actualizar datos de acceso")
            .setView(dialogView)
            .setPositiveButton("Guardar") { _, _ ->
                //val newEmail = emailEt.text.toString()
                val currentPass = passCurrentEt.text.toString()
                val newPass = passNewEt.text.toString()

                val user = FirebaseAuth.getInstance().currentUser

                if (user != null) {
                    val credential = EmailAuthProvider.getCredential(user.email!!, currentPass)

                    user.reauthenticate(credential)
                        .addOnSuccessListener {
                            //if (newEmail.isNotEmpty()) user.updateEmail(newEmail)
                            if (newPass.isNotEmpty()) user.updatePassword(newPass)
                            Toast.makeText(this, "Actualizado correctamente", Toast.LENGTH_SHORT).show()
                        }
                        .addOnFailureListener {
                            Toast.makeText(this, "Contraseña actual incorrecta", Toast.LENGTH_LONG).show()
                        }
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun uriToBitmap(uri: Uri): Bitmap? {
        return try {
            val inputStream = contentResolver.openInputStream(uri)
            val bitmap = android.graphics.BitmapFactory.decodeStream(inputStream)
            inputStream?.close()
            bitmap
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
