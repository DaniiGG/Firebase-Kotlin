package dam.moviles.proyecto10_dual.vista

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import dam.moviles.proyecto10_dual.R
import dam.moviles.proyecto10_dual.databinding.FragmentErrorBinding

class ErrorFragment : Fragment() {

    private lateinit var binding: FragmentErrorBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        inicializarBinding(inflater, container)
        inicializarMensajeError()
        inicializarBoton()
        // Inflate the layout for this fragment
        return binding.root
    }

    fun inicializarBinding(inflater: LayoutInflater, container: ViewGroup?){
        binding = FragmentErrorBinding.inflate(inflater, container, false)
    }
    fun inicializarBoton(){
        binding.btnAtrasErr.setOnClickListener{
            findNavController().popBackStack()
        }

    }

    fun inicializarMensajeError(){
        val mensaje = ErrorFragmentArgs.fromBundle(requireArguments()).mensajeError
        binding.txtError.text=mensaje
    }
}