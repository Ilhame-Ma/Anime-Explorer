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
import com.extra.opexplorer.MenuActivity
import com.extra.opexplorer.R
import com.extra.opexplorer.viewmodel.Auth.AuthState
import com.extra.opexplorer.viewmodel.Auth.AuthViewModel
import com.extra.opexplorer.databinding.ActivityAuthBinding
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.launch

class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding
    private lateinit var credentialManager: CredentialManager
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (viewModel.isLoggedIn()) {
            goToMain()
            return
        }

        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        credentialManager = CredentialManager.create(this)

        binding.btnLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            //finish()
        }

        binding.btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
            //finish()
        }

        binding.btnGoogleSignIn.setOnClickListener {
            signInWithGoogle()
        }

        observeViewModel()
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.authState.collect { state ->
                when (state) {
                    is AuthState.Loading -> {
                        binding.progressBar.visibility = View.VISIBLE
                        binding.btnGoogleSignIn.isEnabled = false
                    }
                    is AuthState.Success -> {
                        binding.progressBar.visibility = View.GONE
                        binding.btnGoogleSignIn.isEnabled = true
                        goToMain()
                    }
                    is AuthState.Error -> {
                        binding.progressBar.visibility = View.GONE
                        binding.btnGoogleSignIn.isEnabled = true
                        Toast.makeText(this@AuthActivity, state.message, Toast.LENGTH_LONG).show()
                    }
                    else -> {
                        binding.progressBar.visibility = View.GONE
                        binding.btnGoogleSignIn.isEnabled = true
                    }
                }
            }
        }
    }


    private fun signInWithGoogle() {
        // Se crea la opción para iniciar sesión con Google indicando el ID cliente del Servidor
        val googleIdOption = GetGoogleIdOption.Builder()
            .setServerClientId(getString(R.string.client_id))
            .setFilterByAuthorizedAccounts(false)
            .build()

        // Se solicita la solicitud de credenciales
        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        lifecycleScope.launch {
            try {
                // Se recupera la credencial seleccionada por el usuario
                val result: GetCredentialResponse = credentialManager.getCredential(this@AuthActivity, request)
                val credential = result.credential

                if (credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                    // Se extrae el token de la credencial
                    val googleCredential = GoogleIdTokenCredential.createFrom(credential.data)
                    val idToken = googleCredential.idToken
                    if (idToken != null) {
                        viewModel.signInWithGoogle(idToken)
                    } else {
                        Toast.makeText(this@AuthActivity, "Token de Google nulo", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@AuthActivity, "Credencial no reconocida.", Toast.LENGTH_SHORT).show()
                }
            } catch (e: GetCredentialException) {
                Toast.makeText(this@AuthActivity, "Error al obtener credencial: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                Log.e("AuthActivity", "GetCredentialException", e)
            } catch (e: Exception) {
                Toast.makeText(this@AuthActivity, "Error inesperado: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                Log.e("AuthActivity", "Exception", e)
            }
        }
    }

    private fun goToMain() {
        startActivity(Intent(this, MenuActivity::class.java))
        finish()
    }
}
