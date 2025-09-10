package br.com.fichasuperheroi

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FichaHeroiActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fichafinal)

        val codinome = intent.getStringExtra("codinome")
        val alinhamento = intent.getStringExtra("alinhamento")
        val poderes = intent.getStringArrayListExtra("poderes")
        val avatarId = intent.getIntExtra("avatar", R.drawable.superhero)

        val root = findViewById<LinearLayout>(R.id.rootFicha)
        val imgFinal = findViewById<ImageView>(R.id.imgFinalAvatar)
        val textCodinome = findViewById<TextView>(R.id.textCodinome)
        val textAlinhamento = findViewById<TextView>(R.id.textAlinhamento)
        val textPoderes = findViewById<TextView>(R.id.textPoderes)
        val btnEditar = findViewById<Button>(R.id.btnEditar)

        imgFinal.setImageResource(avatarId)
        textCodinome.text = "Codinome: $codinome"
        textAlinhamento.text = "Alinhamento: $alinhamento"
        textPoderes.text = "Poderes: ${poderes?.joinToString(", ")}"

        // Change background color based on alignment (Desafio 2)
        when (alinhamento) {
            "Herói" -> root.setBackgroundResource(R.color.hero_blue)
            "Vilão" -> root.setBackgroundResource(R.color.villain_red)
            else -> root.setBackgroundResource(R.color.anti_grey)
        }

        btnEditar.setOnClickListener {
            val intent = Intent(this, CriacaoHeroiActivity::class.java)
            intent.putExtra("codinome", codinome)
            intent.putExtra("alinhamento", alinhamento)
            intent.putStringArrayListExtra("poderes", poderes)
            intent.putExtra("avatar", avatarId)
            startActivity(intent)
            finish()
        }
    }
}
