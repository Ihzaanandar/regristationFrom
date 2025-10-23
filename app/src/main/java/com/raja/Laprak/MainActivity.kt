package com.raja.Laprak

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.raja.Laprak.ResultActivity.Companion.DATA_AGE
import com.raja.Laprak.ResultActivity.Companion.DATA_EMAIL
import com.raja.Laprak.ResultActivity.Companion.DATA_JK
import com.raja.Laprak.ResultActivity.Companion.DATA_NAMA
import com.raja.Laprak.ResultActivity.Companion.DATA_USERNAME
import com.raja.Laprak.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {

            val nama = binding.nama.text.toString().trim()
            val username = binding.username.text.toString().trim()
            val umur = binding.age.text.toString().trim()
            val email = binding.email.text.toString().trim()
            val password = binding.password.text.toString()
            val confirmPassword = binding.confirmPassword.text.toString()
            val jk = when {
                binding.rdb1.isChecked -> "Laki-laki"
                binding.rdb2.isChecked -> "Perempuan"
                else -> "Tidak memilih"
            }

            // Validasi sederhana
            if (nama.isEmpty() || username.isEmpty() || umur.isEmpty() || email.isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Password tidak sama", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            // Kirim data ke ResultActivity
            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra(DATA_NAMA, nama)
                putExtra(DATA_USERNAME, username)
                putExtra(DATA_AGE, umur)
                putExtra(DATA_EMAIL, email)
                putExtra(DATA_JK, jk)
            }
            startActivity(intent)
        }
    }
}
