package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class DrawerHomeFragment : Fragment(R.layout.fragment_drawer_home) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.btnCatalogo).setOnClickListener {
            findNavController().navigate(R.id.nav_gallery)
        }
        view.findViewById<Button>(R.id.btnProveedores).setOnClickListener {
            findNavController().navigate(R.id.nav_proveedores)
        }
        view.findViewById<Button>(R.id.btnPresentacion).setOnClickListener {
            findNavController().navigate(R.id.nav_slideshow)
        }
    }
}
