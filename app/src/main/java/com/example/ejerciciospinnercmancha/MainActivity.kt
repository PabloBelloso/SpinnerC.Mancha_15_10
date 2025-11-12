package com.example.ejerciciospinnercmancha


import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.ejerciciospinnercmancha.databinding.ActivityMainBinding
import com.example.ejerciciospinnercmancha.databinding.ItemSpinnerBinding

class MainActivity : AppCompatActivity() {

    // ponerlas en el mismo orden correspondiente provincia-imagen
    private val provincias = arrayOf("Albacete", "Ciudad Real", "Cuenca", "Guadalajara", "Toledo")
    private val imagenes = intArrayOf(
        R.drawable.albacete,
        R.drawable.ciudadreal,
        R.drawable.cuenca,
        R.drawable.guadalajara,
        R.drawable.toledo
    )

    private lateinit var  binding: ActivityMainBinding

    private lateinit var fragmentProvincia: Provincia_Spinner_Fragment // ← Crear una variable del tipo de mi fragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        //setContentView(R.layout.activity_main)
        setContentView(binding.root) // para que nos funcione hay que cambiar esto


        // usa binding en lugar de findViewById
        /* val spinner = findViewById<Spinner>(R.id.spinner_provincias)
            val textoSeleccionado = findViewById<TextView>(R.id.textoProvincias)
        */
        val spinner = binding.spinnerProvincias
        // val textoSeleccionado = binding.textoProvincias ESTO YA NO ME HACE FALTA
        fragmentProvincia = Provincia_Spinner_Fragment() // inicializo la variable del tipo fragment


        val adaptador = object : ArrayAdapter<String>(this, R.layout.item_spinner, provincias) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                return crearVistaPersonalizada(position, parent)
            }

            override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
                return crearVistaPersonalizada(position, parent)
            }

            private fun crearVistaPersonalizada(position: Int, parent: ViewGroup): View {

                // Aquí se usa ViewBinding para el item también
                val itemBinding = ItemSpinnerBinding.inflate(layoutInflater, parent, false)

                // Ahora accedo directamente con itemBinding
                itemBinding.imgProvincia.setImageResource(imagenes[position])
                itemBinding.textoProvincias.text = provincias[position]


                return itemBinding.root // devuelvo directamente el itemBinding con el padre
            }
        } // llave del adaptador

        spinner.adapter = adaptador

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                //textoSeleccionado.text = "Provincia seleccionada: ${provincias[position]}"
                fragmentProvincia.actualizarProvincia(imagenes[position],provincias[position])
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        // estoy implementando mi fragment creado dentro de mi actividad;
        // como quiero mostrar la seleccion del spinner tengo que hacerlo después de configurar el mismo.

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_spinner,fragmentProvincia) //recuerda que el segundo parámetro es la instancia del fragment
            .commit()
    }
}