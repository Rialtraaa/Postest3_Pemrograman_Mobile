package com.fakhri.pertemuan3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.fakhri.pertemuan3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USERNAME)
        val email = intent.getStringExtra(DATA_EMAIL)
        val umur = intent.getStringExtra(DATA_UMUR)
        val jk = intent.getStringExtra(DATA_JK)

        binding.apply {
            hasiloutput1.text = nama
            hasiloutput2.text = username
            hasiloutput3.text = email
            hasiloutput4.text = umur
            hasiloutput5.text = jk
        }
    }
    companion object{
        const val DATA_NAMA = "data_nama"
        const val DATA_USERNAME = "data_username"
        const val DATA_EMAIL = "data_email"
        const val DATA_UMUR = "data_umur"
        const val DATA_JK = "data_jk"
        const val DATA_PASSWORD = "data_password"
    }
}