package com.techvalon.calculadoraimc.datasource

import android.annotation.SuppressLint

object Calculation {

    @SuppressLint("DefaultLocale")
    fun calculateIMC (height: String, weight: String, response: (String, Boolean) -> Unit) {
        if (height.isNotEmpty() && weight.isNotEmpty()) {
            val weightFormatted = weight.replace(",", ".").toDoubleOrNull()
            val heightFormatted = height.toDoubleOrNull();

            if (weightFormatted != null && heightFormatted != null) {
                val imc = weightFormatted / (heightFormatted/100 * heightFormatted/100)

                var imcFormated = String.format("%.2f", imc)

                when {
                    imc < 18.5 -> response("IMC: $imcFormated\nAbaixo do Peso", false)
                    imc in 18.5..24.9 -> response("IMC: $imcFormated\nPeso normal", false)
                    imc in 25.0..29.9 -> response("IMC: $imcFormated\nSobrePeso", false)
                    imc in 30.0..34.9 -> response("IMC: $imcFormated\nObesidade (Grau 1)", false)
                    imc in 35.0..39.9 -> response("IMC: $imcFormated\nObesidade (Grau 2)", false)
                    else -> response("IMC: $imcFormated \nObesidade Morbida (Grau 3)", false)
                }
            }

        } else {
            response("Preencha todos os campos!", true)
        }
    }

}