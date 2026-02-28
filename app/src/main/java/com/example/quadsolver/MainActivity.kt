package com.example.quadsolver

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.button.MaterialButton
import kotlin.math.sqrt
import java.util.Locale

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val valorA = findViewById<EditText>(R.id.valorA)
        val valorB = findViewById<EditText>(R.id.valorB)
        val valorC = findViewById<EditText>(R.id.valorC)

        val btnCalcular = findViewById<MaterialButton>(R.id.btnCalcular)

        val resultadoInfo = findViewById<TextView>(R.id.resultadoInfo)
        val resultadoX1 = findViewById<TextView>(R.id.resultadoX1)
        val resultadoX2 = findViewById<TextView>(R.id.resultadoX2)

        fun formatNumber (x : Double) : String{
            return String.format(Locale.US, "%.6f", x).trimEnd('0').trimEnd('.')
        }

        btnCalcular.setOnClickListener {

            val aStr = valorA.text.toString().trim()
            val bStr = valorB.text.toString().trim()
            val cStr = valorC.text.toString().trim()

            if(aStr.isEmpty() || bStr.isEmpty() || cStr.isEmpty())
            {
                Toast.makeText(this, "Por favor ingresa a, b y c", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val a = aStr.toDoubleOrNull()
            val b = bStr.toDoubleOrNull()
            val c = cStr.toDoubleOrNull()

            if(a == null || b== null || c== null)
            {
                Toast.makeText(this, "Ingresa valores numéricos válidos (pueden ser negativos)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            resultadoInfo.text = "Resultado"
            resultadoX1.text = "X1 = ___"
            resultadoX2.text = "X2 = ___"

            if(a == 0.0)
            {
                if(b == 0.0)
                {
                    if(c == 0.0){
                        resultadoX1.text = "X1 = Infinitas soluciones"
                        resultadoX2.text = "X2 = Infinitas soluciones"
                    }
                    else{
                        resultadoX1.text = "X1 = No hay solución"
                        resultadoX2.text = "X2 = No hay solución"
                    }
                } else{
                    val x = -c / b
                    resultadoX1.text = "X1 = ${formatNumber(x)}"
                    resultadoX2.text = "X2 = (lineal)"
                }
                return@setOnClickListener
            }

            val discriminante = (b*b)-(4*a*c)

            if(discriminante >0)
            {
                val sqrtD = sqrt(discriminante)
                val x1 = (-b + sqrtD) / (2 * a)
                val x2 = (-b - sqrtD) / (2 * a)

                resultadoX1.text = "X1 = ${formatNumber(x1)}"
                resultadoX2.text = "X2 = ${formatNumber(x2)}"
            } else if (discriminante == 0.0){

                val x = (-b) / (2 * a)
                resultadoX1.text = "X1 = ${formatNumber(x)}"
                resultadoX2.text = "X2 = ${formatNumber(x)} (raíz doble)"
            }
            else
            {
                val real = (-b) / (2 * a)
                val imag = sqrt(-discriminante) / (2 * a)

                resultadoX1.text = "X₁ = ${formatNumber(real)} + ${formatNumber(imag)}i"
                resultadoX2.text = "X₂ = ${formatNumber(real)} - ${formatNumber(imag)}i"
            }
        }

    }
}