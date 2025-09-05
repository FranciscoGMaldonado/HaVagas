package br.edu.ifsp.scl.ads.prdm.SC3039111.HaVagas

import android.app.AlertDialog
import android.os.Bundle
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNome = findViewById<EditText>(R.id.editNome)
        val editEmail = findViewById<EditText>(R.id.editEmail)
        val editTelefone = findViewById<EditText>(R.id.editTelefone)
        val editCelular = findViewById<EditText>(R.id.editCelular)
        val editDataNascimento = findViewById<EditText>(R.id.editDataNascimento)
        val editVagasInteresse = findViewById<EditText>(R.id.editVagasInteresse)

        val checkReceberEmails = findViewById<CheckBox>(R.id.checkReceberEmails)
        val checkAdicionarCelular = findViewById<CheckBox>(R.id.checkAdicionarCelular)

        val radioGroupTelefone = findViewById<RadioGroup>(R.id.radioGroupTelefone)
        val radioGroupSexo = findViewById<RadioGroup>(R.id.radioGroupSexo)

        val spinnerFormacao = findViewById<Spinner>(R.id.spinnerFormacao)
        val layoutCamposFormacao = findViewById<LinearLayout>(R.id.layoutCamposFormacao)

        val btnSalvar = findViewById<Button>(R.id.btnSalvar)
        val btnLimpar = findViewById<Button>(R.id.btnLimpar)

        var editAnoFormatura: EditText? = null
        var editInstituicao: EditText? = null
        var editTituloMonografia: EditText? = null
        var editOrientador: EditText? = null

        fun formatarTelefone(texto: String): String {
            val digitos = texto.replace("[^0-9]".toRegex(), "")
            return when {
                digitos.length <= 2 -> digitos
                digitos.length <= 6 -> "${digitos.substring(0, 2)} ${digitos.substring(2)}"
                digitos.length <= 10 -> "${digitos.substring(0, 2)} ${digitos.substring(2, 6)}-${digitos.substring(6)}"
                else -> "${digitos.substring(0, 2)} ${digitos.substring(2, 7)}-${digitos.substring(7, 11)}"
            }
        }

        fun formatarData(texto: String): String {
            val digitos = texto.replace("[^0-9]".toRegex(), "")
            return when {
                digitos.length <= 2 -> digitos
                digitos.length <= 4 -> "${digitos.substring(0, 2)}/${digitos.substring(2)}"
                digitos.length <= 8 -> "${digitos.substring(0, 2)}/${digitos.substring(2, 4)}/${digitos.substring(4)}"
                else -> "${digitos.substring(0, 2)}/${digitos.substring(2, 4)}/${digitos.substring(4, 8)}"
            }
        }

        editTelefone.addTextChangedListener(object : TextWatcher {
            private var isUpdating = false
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (isUpdating) return
                isUpdating = true
                val formatted = formatarTelefone(s.toString())
                editTelefone.setText(formatted)
                editTelefone.setSelection(formatted.length)
                isUpdating = false
            }
        })

        editCelular.addTextChangedListener(object : TextWatcher {
            private var isUpdating = false
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (isUpdating) return
                isUpdating = true
                val formatted = formatarTelefone(s.toString())
                editCelular.setText(formatted)
                editCelular.setSelection(formatted.length)
                isUpdating = false
            }
        })

        editDataNascimento.addTextChangedListener(object : TextWatcher {
            private var isUpdating = false
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (isUpdating) return
                isUpdating = true
                val formatted = formatarData(s.toString())
                editDataNascimento.setText(formatted)
                editDataNascimento.setSelection(formatted.length)
                isUpdating = false
            }
        })

        val opcoes = arrayOf("Selecione", "Fundamental", "Médio", "Graduação",
            "Especialização", "Mestrado", "Doutorado")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, opcoes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFormacao.adapter = adapter

        checkAdicionarCelular.setOnCheckedChangeListener { _, isChecked ->
            editCelular.visibility = if (isChecked) View.VISIBLE else View.GONE
        }

        spinnerFormacao.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                layoutCamposFormacao.removeAllViews()
                editAnoFormatura = null
                editInstituicao = null
                editTituloMonografia = null
                editOrientador = null

                if (position == 0) return

                val formacao = opcoes[position]

                when (formacao) {
                    "Fundamental", "Médio" -> {
                        val label = TextView(this@MainActivity)
                        label.text = "Ano de Formatura:"
                        layoutCamposFormacao.addView(label)

                        editAnoFormatura = EditText(this@MainActivity).apply {
                            hint = "Digite o ano"
                            inputType = InputType.TYPE_CLASS_NUMBER
                        }
                        layoutCamposFormacao.addView(editAnoFormatura)
                    }

                    "Graduação", "Especialização" -> {
                        val labelAno = TextView(this@MainActivity)
                        labelAno.text = "Ano de Conclusão:"
                        layoutCamposFormacao.addView(labelAno)

                        editAnoFormatura = EditText(this@MainActivity).apply {
                            hint = "Digite o ano"
                            inputType = InputType.TYPE_CLASS_NUMBER
                        }
                        layoutCamposFormacao.addView(editAnoFormatura)

                        val labelInst = TextView(this@MainActivity)
                        labelInst.text = "Instituição:"
                        layoutCamposFormacao.addView(labelInst)

                        editInstituicao = EditText(this@MainActivity).apply {
                            hint = "Digite a instituição"
                        }
                        layoutCamposFormacao.addView(editInstituicao)
                    }

                    "Mestrado", "Doutorado" -> {
                        val labelAno = TextView(this@MainActivity)
                        labelAno.text = "Ano de Conclusão:"
                        layoutCamposFormacao.addView(labelAno)

                        editAnoFormatura = EditText(this@MainActivity).apply {
                            hint = "Digite o ano"
                            inputType = InputType.TYPE_CLASS_NUMBER
                        }
                        layoutCamposFormacao.addView(editAnoFormatura)

                        val labelInst = TextView(this@MainActivity)
                        labelInst.text = "Instituição:"
                        layoutCamposFormacao.addView(labelInst)

                        editInstituicao = EditText(this@MainActivity).apply {
                            hint = "Digite a instituição"
                        }
                        layoutCamposFormacao.addView(editInstituicao)

                        val labelTitulo = TextView(this@MainActivity)
                        labelTitulo.text = "Título da Monografia:"
                        layoutCamposFormacao.addView(labelTitulo)

                        editTituloMonografia = EditText(this@MainActivity).apply {
                            hint = "Digite o título"
                        }
                        layoutCamposFormacao.addView(editTituloMonografia)

                        val labelOrientador = TextView(this@MainActivity)
                        labelOrientador.text = "Orientador:"
                        layoutCamposFormacao.addView(labelOrientador)

                        editOrientador = EditText(this@MainActivity).apply {
                            hint = "Digite o nome do orientador"
                        }
                        layoutCamposFormacao.addView(editOrientador)
                    }
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnSalvar.setOnClickListener {
            val dados = StringBuilder()
            dados.append("DADOS DO CADASTRO:\n\n")

            val nome = editNome.text.toString().trim()
            if (nome.isNotEmpty()) {
                dados.append("Nome: $nome\n")
            }

            val email = editEmail.text.toString().trim()
            if (email.isNotEmpty()) {
                dados.append("E-mail: $email\n")
                dados.append("Receber e-mails: ${if (checkReceberEmails.isChecked) "Sim" else "Não"}\n")
            }

            val telefone = editTelefone.text.toString().trim()
            if (telefone.isNotEmpty()) {
                dados.append("Telefone: $telefone")
                when (radioGroupTelefone.checkedRadioButtonId) {
                    R.id.radioComercial -> dados.append(" (Comercial)")
                    R.id.radioResidencial -> dados.append(" (Residencial)")
                }
                dados.append("\n")
            }

            if (checkAdicionarCelular.isChecked) {
                val celular = editCelular.text.toString().trim()
                if (celular.isNotEmpty()) {
                    dados.append("Celular: $celular\n")
                }
            }

            when (radioGroupSexo.checkedRadioButtonId) {
                R.id.radioMasculino -> dados.append("Sexo: Masculino\n")
                R.id.radioFeminino -> dados.append("Sexo: Feminino\n")
            }

            val dataNasc = editDataNascimento.text.toString().trim()
            if (dataNasc.isNotEmpty()) {
                dados.append("Data de Nascimento: $dataNasc\n")
            }

            val formacao = spinnerFormacao.selectedItem.toString()
            if (formacao != "Selecione") {
                dados.append("Formação: $formacao\n")

                editAnoFormatura?.let {
                    val ano = it.text.toString().trim()
                    if (ano.isNotEmpty()) {
                        dados.append("Ano: $ano\n")
                    }
                }

                editInstituicao?.let {
                    val instituicao = it.text.toString().trim()
                    if (instituicao.isNotEmpty()) {
                        dados.append("Instituição: $instituicao\n")
                    }
                }

                editTituloMonografia?.let {
                    val titulo = it.text.toString().trim()
                    if (titulo.isNotEmpty()) {
                        dados.append("Título da Monografia: $titulo\n")
                    }
                }

                editOrientador?.let {
                    val orientador = it.text.toString().trim()
                    if (orientador.isNotEmpty()) {
                        dados.append("Orientador: $orientador\n")
                    }
                }
            }

            val vagas = editVagasInteresse.text.toString().trim()
            if (vagas.isNotEmpty()) {
                dados.append("Vagas de Interesse: $vagas\n")
            }

            AlertDialog.Builder(this)
                .setTitle("Dados Salvos")
                .setMessage(dados.toString())
                .setPositiveButton("OK", null)
                .show()
        }

        btnLimpar.setOnClickListener {
            editNome.setText("")
            editEmail.setText("")
            editTelefone.setText("")
            editCelular.setText("")
            editDataNascimento.setText("")
            editVagasInteresse.setText("")

            checkReceberEmails.isChecked = false
            checkAdicionarCelular.isChecked = false
            editCelular.visibility = View.GONE

            radioGroupTelefone.clearCheck()
            radioGroupSexo.clearCheck()

            spinnerFormacao.setSelection(0)
            layoutCamposFormacao.removeAllViews()
        }
    }
}