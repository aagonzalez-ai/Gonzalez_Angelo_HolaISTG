package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ProductosFragment : Fragment(R.layout.fragment_productos) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val lista = view.findViewById<LinearLayout>(R.id.lista)
        Datos.productos.forEach { nombre ->
            val boton = com.google.android.material.button.MaterialButton(requireContext()).apply {
                layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
                text = nombre
                isAllCaps = false
                setOnClickListener {
                    val nav = findNavController()
                    if (nav.currentDestination?.id == R.id.productosFragment) {
                        nav.navigate(R.id.action_productos_to_detalle, bundleOf("producto" to nombre))
                    }
                }
            }
            lista.addView(boton)
        }
    }
}
