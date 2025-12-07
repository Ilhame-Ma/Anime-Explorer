package com.extra.opexplorer.ui.auth

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import com.extra.opexplorer.MenuActivity
import com.extra.opexplorer.R
import com.extra.opexplorer.viewmodel.Auth.RegisterViewModel
import com.extra.opexplorer.databinding.ActivityRegisterBinding
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private val viewModel: RegisterViewModel by viewModels()
    private lateinit var credentialManager: CredentialManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        credentialManager = CredentialManager.create(this)

        binding.back.setOnClickListener {
            //onBackPressedDispatcher.onBackPressed()
            finish()
        }

        binding.createAccountBtn.setOnClickListener {
            val name = binding.nameRegister.text.toString().trim()
            val username = binding.usernameRegister.text.toString().trim()
            val email = binding.emailRegister.text.toString().trim()
            val password = binding.passwordRegister.text.toString().trim()
            viewModel.register(name, username, email, password)
        }

        binding.googleBtn.setOnClickListener {
            signInWithGoogle()
        }

        binding.loginTV.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        observeViewModel()
    }

    private fun signInWithGoogle() {
        val googleIdOption = GetGoogleIdOption.Builder()
            .setServerClientId(getString(R.string.client_id))
            .setFilterByAuthorizedAccounts(false)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        lifecycleScope.launch {
            try {
                val result: GetCredentialResponse = credentialManager.getCredential(this@RegisterActivity, request)
                val credential = result.credential

                if (credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                    val googleCredential = GoogleIdTokenCredential.createFrom(credential.data)
                    val idToken = googleCredential.idToken
                    if (idToken != null) {
                        //viewModel.signInWithGoogle(idToken)
                        viewModel.registerWithGoogle(idToken)
                    } else {
                        Toast.makeText(this@RegisterActivity, "Token de Google nulo", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@RegisterActivity, "Credencial no reconocida.", Toast.LENGTH_SHORT).show()
                }
            } catch (e: GetCredentialException) {
                Toast.makeText(this@RegisterActivity, "Error al obtener credencial: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                Log.e("AuthActivity", "GetCredentialException", e)
            } catch (e: Exception) {
                Toast.makeText(this@RegisterActivity, "Error inesperado: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                Log.e("AuthActivity", "Exception", e)
            }
        }
    }
    private fun observeViewModel() {
        viewModel.isLoading.observe(this) { loading ->
            binding.loadingProgress.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.registerResult.observe(this) { success ->
            if (success) {
                startActivity(Intent(this, MenuActivity::class.java))
                finish()
            }
        }

        viewModel.errorMessage.observe(this) { error ->
            if (!error.isNullOrBlank()) {
                Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            }
        }
    }
}