package dam.moviles.proyecto10_dual.modelo

import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

interface LoginManager {
    fun crearUsuario(
        correo: String,
        clave: String,
        nombre: String,
        direccion: String,
        ciudad: String,
        lambdaExito: (Usuario) -> Unit,
        lambdaError: (String) -> Unit

    )

    fun login(
        correo: String,
        clave: String,
        lambdaExito: (Usuario) -> Unit,
        lambdaError: (String) -> Unit

    )

    fun logout()

}
fun getLoginManager():LoginManager = FirebaseLogin()