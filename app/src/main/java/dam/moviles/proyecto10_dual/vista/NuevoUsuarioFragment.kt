package dam.moviles.proyecto10_dual.vista

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.NavController
import androidx.navigation.NavDirections
import androidx.navigation.fragment.findNavController
import dam.moviles.proyecto10_dual.R
import dam.moviles.proyecto10_dual.databinding.FragmentNuevoUsuarioBinding
import dam.moviles.proyecto10_dual.modelo.NavegadorError
import dam.moviles.proyecto10_dual.modelo.getLoginManager

class NuevoUsuarioFragment : Fragment(), NavegadorError {

 lateinit var binding : FragmentNuevoUsuarioBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        inicializarBinding(inflater, container)
        inicializarBoton()
        // Inflate the layout for this fragment
        return binding.root
    }

    override fun getNavController(): NavController =findNavController()

    override fun getFlechaNavegacionPantallaError(m: String): NavDirections = NuevoUsuarioFragmentDirections.actionNuevoUsuarioFragmentToErrorFragment(m)

    fun inicializarBinding(inflater: LayoutInflater, container: ViewGroup?){
        binding = FragmentNuevoUsuarioBinding.inflate(inflater, container, false)
    }

    fun inicializarBoton() {
        binding.btnNuevoUsuario.setOnClickListener {

            getLoginManager().crearUsuario(

                binding.txtUsuario.text.toString(),

                binding.txtClave.text.toString(),

                binding.txtNombreCompleto.text.toString(),

                binding.txtDireccion.text.toString(),

                binding.txtCiudad.text.toString(),

                lambdaExito = {

                    val nc = findNavController()

                    val flecha = NuevoUsuarioFragmentDirections

                        .actionNuevoUsuarioFragmentToCorreoEnviadoFragment()

                    nc.navigate(flecha)

                },

                lambdaError = { m -> navegarPantallaError(m) }
            )

        }
    }
}