package com.fakhri.pertemuan3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.fakhri.pertemuan3.ResultActivity.Companion.DATA_JK
import com.fakhri.pertemuan3.ResultActivity.Companion.DATA_NAMA
import com.fakhri.pertemuan3.ResultActivity.Companion.DATA_EMAIL
import com.fakhri.pertemuan3.ResultActivity.Companion.DATA_UMUR
import com.fakhri.pertemuan3.ResultActivity.Companion.DATA_USERNAME
import com.fakhri.pertemuan3.ResultActivity.Companion.DATA_PASSWORD
import com.fakhri.pertemuan3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var nama = ""
    private var username = ""
    private var email = ""
    private var umur = ""
    private var jk = ""
    private var password = ""
    private var confirmPassword = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        binding.apply {
            tombolsubmit.setOnClickListener {
                nama = isinama.text.toString()
                username = isiusername.text.toString()
                email = isiemail.text.toString()
                umur = isiumur.text.toString()
                if (rdb1.isChecked){
                    jk = "Laki-laki"
                }
                else if(rdb2.isChecked){
                    jk = "Perempuan"
                }
                password = isipassword.text.toString()
                confirmPassword = isiconfirm.text.toString()
                if (password != confirmPassword) {
                    Toast.makeText(this@MainActivity, "Password Does Not Match!!!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val intent = Intent(this@MainActivity, ResultActivity::class.java)
                intent.putExtra(DATA_NAMA,nama)
                intent.putExtra(DATA_USERNAME,username)
                intent.putExtra(DATA_EMAIL,email)
                intent.putExtra(DATA_UMUR,umur)
                intent.putExtra(DATA_JK, jk)
                intent.putExtra(DATA_PASSWORD, password)
                startActivity(intent)
            }
        }
    }
}