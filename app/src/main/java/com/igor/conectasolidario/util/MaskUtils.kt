package com.igor.conectasolidario.util

import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText

/**
 * TextWatcher genérico que aplica máscara de formatação em campos EditText.
 * Uso: editText.addTextChangedListener(MaskUtils.mask("###.###.###-##", editText))
 */
object MaskUtils {

    fun mask(mask: String, editText: EditText): TextWatcher {
        return object : TextWatcher {
            var isUpdating = false
            var oldText = ""

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val str = unmask(s.toString())
                var formatted = ""

                if (isUpdating) {
                    oldText = str
                    isUpdating = false
                    return
                }

                var i = 0
                for (m in mask.toCharArray()) {
                    if (m != '#' && str.length > oldText.length) {
                        formatted += m
                        continue
                    }
                    try {
                        formatted += str[i]
                    } catch (e: Exception) {
                        break
                    }
                    i++
                }

                isUpdating = true
                editText.setText(formatted)
                editText.setSelection(formatted.length)
                oldText = str
            }

            override fun afterTextChanged(s: Editable?) {}
        }
    }

    fun unmask(s: String): String {
        return s.replace("[^\\d]".toRegex(), "")
    }

    // Máscaras pré-definidas
    const val CPF_MASK = "###.###.###-##"
    const val CNPJ_MASK = "##.###.###/####-##"
    const val TELEFONE_MASK = "(##) #####-####"
    const val CEP_MASK = "#####-###"
}
