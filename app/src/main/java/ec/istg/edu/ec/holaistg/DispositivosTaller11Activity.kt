package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
class DispositivosTaller11Activity : AppCompatActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  setContentView(R.layout.activity_dispositivos_t11)
  val lv = findViewById<ListView>(R.id.lvDispositivos)
  // Cambiar a true temporalmente para probar 24 filas en Logcat.
  val pruebaReciclaje = false
  val datos = if (pruebaReciclaje) List(3) { Catalogo.dispositivos }.flatten() else Catalogo.dispositivos
  val adaptador = DispositivoTaller11Adapter(this, datos)
  lv.adapter = adaptador
  lv.setOnItemClickListener { _, _, position, _ ->
   val d = adaptador.getItem(position)
   startActivity(Intent(this, DetalleActivity::class.java).apply {
    putExtra(DetalleActivity.EXTRA_NOMBRE, d.nombre)
    putExtra(DetalleActivity.EXTRA_DESCRIPCION, d.descripcion)
    putExtra(DetalleActivity.EXTRA_ICONO, d.icono)
   })
  }
  findViewById<Button>(R.id.btnLibros).setOnClickListener { startActivity(Intent(this, LibrosActivity::class.java)) }
 }
}
