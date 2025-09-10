package br.com.fichasuperheroi

import android.content.Intent
import android.content.Context
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import org.json.JSONObject

class CriacaoHeroiActivity : AppCompatActivity() {

    private val avatars = listOf(
        R.drawable.batman,
        R.drawable.flash,
        R.drawable.superman

    )
    private var avatarIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_criacao_heroi)

        val textBoasVindas = findViewById<TextView>(R.id.textBoasVindas)
        val radioAlinhamento = findViewById<RadioGroup>(R.id.radioAlinhamento)
        val rbHeroi = findViewById<RadioButton>(R.id.rbHeroi)
        val rbVilao = findViewById<RadioButton>(R.id.rbVilao)
        val rbAnti = findViewById<RadioButton>(R.id.rbAntiHeroi)
        val cbVoo = findViewById<CheckBox>(R.id.cbVoo)
        val cbForca = findViewById<CheckBox>(R.id.cbForca)
        val cbTelepatia = findViewById<CheckBox>(R.id.cbTelepatia)
        val cbRajada = findViewById<CheckBox>(R.id.cbRajada)
        val cbVelocidade = findViewById<CheckBox>(R.id.cbVelocidade)
        val imgAvatar = findViewById<ImageView>(R.id.imgAvatar)
        val btnGerar = findViewById<Button>(R.id.btnGerarFicha)

        val codinome = intent.getStringExtra("codinome") ?: ""
        textBoasVindas.text = "Personalize o perfil de: $codinome"

        // If editing, prefill fields
        val incomingAlinhamento = intent.getStringExtra("alinhamento")
        val incomingPoderes = intent.getStringArrayListExtra("poderes")
        val incomingAvatar = intent.getIntExtra("avatar", -1)

        if (incomingAlinhamento != null) {
            when (incomingAlinhamento) {
                "Herói" -> rbHeroi.isChecked = true
                "Vilão" -> rbVilao.isChecked = true
                "Anti-herói" -> rbAnti.isChecked = true
            }
        }

        if (incomingPoderes != null && incomingPoderes.isNotEmpty()) {
            cbVoo.isChecked = incomingPoderes.contains(cbVoo.text.toString())
            cbForca.isChecked = incomingPoderes.contains(cbForca.text.toString())
            cbTelepatia.isChecked = incomingPoderes.contains(cbTelepatia.text.toString())
            cbRajada.isChecked = incomingPoderes.contains(cbRajada.text.toString())
            cbVelocidade.isChecked = incomingPoderes.contains(cbVelocidade.text.toString())
        }

        if (incomingAvatar != -1) {
            avatarIndex = avatars.indexOf(incomingAvatar).coerceAtLeast(0)
            imgAvatar.setImageResource(avatars[avatarIndex])
        } else {
            imgAvatar.setImageResource(avatars[avatarIndex])
        }

        imgAvatar.setOnClickListener {
            avatarIndex = (avatarIndex + 1) % avatars.size
            imgAvatar.setImageResource(avatars[avatarIndex])
        }

        btnGerar.setOnClickListener {
            val alinhamento = when (radioAlinhamento.checkedRadioButtonId) {
                R.id.rbHeroi -> "Herói"
                R.id.rbVilao -> "Vilão"
                else -> "Anti-herói"
            }

            val poderes = arrayListOf<String>()
            if (cbVoo.isChecked) poderes.add(cbVoo.text.toString())
            if (cbForca.isChecked) poderes.add(cbForca.text.toString())
            if (cbTelepatia.isChecked) poderes.add(cbTelepatia.text.toString())
            if (cbRajada.isChecked) poderes.add(cbRajada.text.toString())
            if (cbVelocidade.isChecked) poderes.add(cbVelocidade.text.toString())

            // Save full hero object as JSON in SharedPreferences (Desafio 3)
            val heroJson = JSONObject()
            heroJson.put("codinome", codinome)
            heroJson.put("alinhamento", alinhamento)
            val arr = JSONArray()
            for (p in poderes) arr.put(p)
            heroJson.put("poderes", arr)
            heroJson.put("avatar", avatars[avatarIndex])

            val prefs = getSharedPreferences("ficha_prefs", Context.MODE_PRIVATE)
            prefs.edit().putString("last_hero", heroJson.toString()).apply()
            // Also save codinome for backward compatibility
            prefs.edit().putString("codinome", codinome).apply()

            val intent = Intent(this, FichaHeroiActivity::class.java)
            intent.putExtra("codinome", codinome)
            intent.putExtra("alinhamento", alinhamento)
            intent.putStringArrayListExtra("poderes", poderes)
            intent.putExtra("avatar", avatars[avatarIndex])
            startActivity(intent)
        }
    }
}
