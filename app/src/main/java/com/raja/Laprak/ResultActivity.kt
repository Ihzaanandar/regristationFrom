package com.raja.Laprak

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.raja.Laprak.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    companion object {
        const val DATA_NAMA = "data_nama"
        const val DATA_USERNAME = "data_username"
        const val DATA_AGE = "data_age"
        const val DATA_EMAIL = "data_email"
        const val DATA_JK = "data_jk"
    }

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari intent
        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USERNAME)
        val umur = intent.getStringExtra(DATA_AGE)
        val email = intent.getStringExtra(DATA_EMAIL)
        val jk = intent.getStringExtra(DATA_JK)



        // Tampilkan data ke layout
        binding.tampilNama.text = "Full Name: $nama"
        binding.tampilUsername.text = "Username: $username"
        binding.tampilUmur.text = "Age: $umur"
        binding.tampilEmail.text = "Email: $email"
        binding.tampilJenisKelamin.text = "Gender: $jk"
    }
}
