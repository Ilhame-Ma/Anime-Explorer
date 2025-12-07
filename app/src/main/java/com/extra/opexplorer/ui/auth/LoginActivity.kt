package com.extra.opexplorer.ui.auth

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.lifecycleScope
import com.extra.opexplorer.MenuActivity
import com.extra.opexplorer.R
import com.extra.opexplorer.viewmodel.Auth.LoginViewModel
import com.extra.opexplorer.databinding.ActivityLoginBinding
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()
    private lateinit var credentialManager: CredentialManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            //onBackPressedDispatcher.onBackPressed()
            finish()
        }

        credentialManager = CredentialManager.create(this)

        binding.loginBtn.setOnClickListener {
            val email = binding.emailLogin.text.toString().trim()
            val password = binding.passwordLogin.text.toString().trim()
            viewModel.login(email, password)
        }

        binding.googleBtn.setOnClickListener {
            signInWithGoogle()
        }

        binding.registerTV.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
            finish()
        }

        observeViewModel()
    }

    private fun observeViewModel() {
        viewModel.isLoading.observe(this) { isLoading ->
            binding.loadingProgress.visibility = if (isLoading) android.view.View.VISIBLE else android.view.View.GONE
        }

        viewModel.loginResult.observe(this) { success ->
            if (success) {
                startActivity(Intent(this, MenuActivity::class.java))
                finish()
            }
        }

        viewModel.errorMessage.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        }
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
                val result: GetCredentialResponse = credentialManager.getCredential(this@LoginActivity, request)
                val credential = result.credential

                if (credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                    val googleCredential = GoogleIdTokenCredential.createFrom(credential.data)
                    val idToken = googleCredential.idToken
                    if (idToken != null) {
                        //viewModel.signInWithGoogle(idToken)
                        viewModel.loginrWithGoogle(idToken)
                    } else {
                        Toast.makeText(this@LoginActivity, "Token de Google nulo", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@LoginActivity, "Credencial no reconocida.", Toast.LENGTH_SHORT).show()
                }
            } catch (e: GetCredentialException) {
                Toast.makeText(this@LoginActivity, "Error al obtener credencial: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                Log.e("AuthActivity", "GetCredentialException", e)
            } catch (e: Exception) {
                Toast.makeText(this@LoginActivity, "Error inesperado: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                Log.e("AuthActivity", "Exception", e)
            }
        }
    }
}
