package com.example.practicadelsdksupabaselistview

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.practicadelsdksupabaselistview.Adapters.AlumnoAdapter
import com.example.practicadelsdksupabaselistview.Models.Alumno
import com.example.practicadelsdksupabaselistview.Models.Materia
import com.example.practicadelsdksupabaselistview.Services.SupabaseManager
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import ec.edu.uteq.app.utils.SupabaseErrorHandler
import io.github.jan.supabase.exceptions.RestException
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class mainContenedores : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_contenedores)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val actvMaterias = findViewById<MaterialAutoCompleteTextView>(R.id.actvListaMaterias)
        val actvListaNiveles = findViewById<MaterialAutoCompleteTextView>(R.id.actvListaNiveles)
        val lvAlumnos = findViewById<ListView>(R.id.lvAlumnos)

        actvMaterias.threshold = 0
        actvListaNiveles.threshold = 0

        actvListaNiveles.setOnItemClickListener { _, _, position, _ ->
            actvMaterias.setText("")
            cargarMaterias(actvMaterias, position + 1)
        }

        actvMaterias.setOnItemClickListener { _, _, _, _ ->
            cargarAlumnos(lvAlumnos)
        }

        cargarAlumnos(lvAlumnos)
    }

    private fun cargarMaterias(actvMaterias: MaterialAutoCompleteTextView, nivel: Int) {
        lifecycleScope.launch {
            val lstMaterias = ArrayList<String>()
            try {
                val listaMaterias = withContext(Dispatchers.IO) {
                    SupabaseManager.client
                        .from("materias")
                        .select {
                            filter {
                                eq("nivel", nivel)
                            }
                            order("nombre", Order.ASCENDING)
                        }
                        .decodeList<Materia>()
                }

                for (materia in listaMaterias) {
                    lstMaterias.add(materia.nombre ?: "")
                }
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@mainContenedores, e)
            } catch (e: Exception) {
                Toast.makeText(
                    this@mainContenedores,
                    "Error al cargar materias: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                val adapter = ArrayAdapter(
                    this@mainContenedores,
                    android.R.layout.simple_spinner_dropdown_item,
                    lstMaterias
                )
                actvMaterias.setAdapter(adapter)
            }
        }
    }

    private fun cargarAlumnos(lvAlumnos: ListView) {
        lifecycleScope.launch {
            var lstAlumnos = ArrayList<Alumno>()
            try {
                lstAlumnos = ArrayList(
                    withContext(Dispatchers.IO) {
                        SupabaseManager.client
                            .from("alumnos")
                            .select {
                                order("nombres", Order.ASCENDING)
                            }
                            .decodeList<Alumno>()
                    }
                )
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@mainContenedores, e)
            } catch (e: Exception) {
                Toast.makeText(
                    this@mainContenedores,
                    "Error al cargar alumnos: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                val adapter = AlumnoAdapter(this@mainContenedores, lstAlumnos)
                lvAlumnos.adapter = adapter
                adapter.notifyDataSetChanged()
            }
        }
    }
}
