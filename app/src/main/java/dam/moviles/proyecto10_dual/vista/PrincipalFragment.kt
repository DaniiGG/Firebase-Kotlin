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
import dam.moviles.proyecto10_dual.modelo.NavegadorError

class PrincipalFragment : Fragment(), NavegadorError {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_principal, container, false)
    }

    override fun getNavController(): NavController =findNavController()

    override fun getFlechaNavegacionPantallaError(m: String): NavDirections = PrincipalFragmentDirections.actionPrincipalFragmentToErrorFragment(m)

}