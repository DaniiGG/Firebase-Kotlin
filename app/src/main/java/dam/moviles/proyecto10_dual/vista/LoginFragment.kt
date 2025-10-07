package dam.moviles.proyecto10_dual.vista

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.navigation.NavDirections
import androidx.navigation.fragment.findNavController
import dam.moviles.proyecto10_dual.R
import dam.moviles.proyecto10_dual.databinding.FragmentLoginBinding
import dam.moviles.proyecto10_dual.modelo.NavegadorError
import dam.moviles.proyecto10_dual.modelo.Sesion
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class LoginFragment : Fragment(), NavegadorError {

    private lateinit var binding: FragmentLoginBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        inicializarBinding(inflater, container)
        inicializarInterfaz()
        inicializarBotones()
        // Inflate the layout for this fragment
        return binding.root
    }

    private fun inicializarBinding(inflater: LayoutInflater, container: ViewGroup?){
        binding = FragmentLoginBinding.inflate(inflater, container, false)


    }

    override fun getNavController(): NavController =findNavController()

    override fun getFlechaNavegacionPantallaError(m: String): NavDirections = LoginFragmentDirections.actionLoginFragmentToErrorFragment(m)

    fun inicializarInterfaz(){
        if(Sesion.getInstancia().sesionIniciada()){
            activity?.finish()
            System.exit(0)
        }else{
            lifecycleScope.launch {
                delay(2000)
                mostrarCapaLogin()
            }
        }
    }

    fun mostrarCapaLogin(){

        binding.capa1.visibility = View.GONE
        binding.capa2.visibility = View.VISIBLE

    }

    fun inicializarBotones(){
        binding.txtNuevoUsuario.setOnClickListener{
            val nc = findNavController()
            val flecha = LoginFragmentDirections.actionLoginFragmentToNuevoUsuarioFragment()
            nc.navigate(flecha)
        }
    }

    pag 23 hacer login

}