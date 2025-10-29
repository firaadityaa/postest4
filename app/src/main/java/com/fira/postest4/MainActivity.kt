package com.fira.postest4

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.fira.postest4.DatabaseWarga
import com.fira.postest4.Warga
import com.fira.postest4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var dbWarga: DatabaseWarga
    private lateinit var wargaDao: WargaDao
    private lateinit var appExecutors: AppExecutor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        appExecutors = AppExecutor()
        dbWarga = DatabaseWarga.getDatabase(applicationContext)
        wargaDao = dbWarga.wargaDao()

        val statusList = listOf("Belum Menikah", "Menikah", "Cerai")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerStatus.adapter = adapter

        wargaDao.getAllWarga().observe(this, Observer { list ->
            if (list.isEmpty()) {
                binding.tvWarga.text = "Daftar Warga Negara:"
                binding.tvWarga2.text = "Belum ada data warga yang tersimpan."
            } else {
                val hasil = buildString {
                    list.forEachIndexed { index, data ->
                        append("${index + 1}. ${data.nama} (${data.jk}) - ${data.status}\n")
                        append("NIK: ${data.nik}\n")
                        append("Alamat: RT ${data.rt}/RW ${data.rw}, ${data.desa}, ${data.kec}, ${data.kab}\n\n")
                    }
                }
                binding.tvWarga2.text = hasil
            }
        })

        binding.btnSimpan.setOnClickListener {
            val nama = binding.etNama.text.toString()
            val nik = binding.etNik.text.toString()
            val kab = binding.etKabupaten.text.toString()
            val kec = binding.etKecamatan.text.toString()
            val desa = binding.etDesa.text.toString()
            val rt = binding.etRt.text.toString()
            val rw = binding.etRw.text.toString()
            val jk = if (binding.rbLaki.isChecked) "Laki-laki" else "Perempuan"
            val status = binding.spinnerStatus.selectedItem.toString()

            if (nama.isEmpty() || nik.isEmpty() || kab.isEmpty() || kec.isEmpty() || desa.isEmpty() || rt.isEmpty() || rw.isEmpty() || jk.isEmpty() || status.isEmpty()) {
                Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val warga = Warga(
                nik = nik.toInt(),
                nama = nama,
                kab = kab,
                kec = kec,
                desa = desa,
                rt = rt.toInt(),
                rw = rw.toInt(),
                jk = jk,
                status = status
            )

            appExecutors.diskIO.execute {
                wargaDao.insert(warga)
                runOnUiThread {
                    Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
                    resetForm()
                }
            }
        }

        binding.btnReset.setOnClickListener {
            appExecutors.diskIO.execute {
                wargaDao.deleteAll()
                wargaDao.resetAutoIncrement()
                runOnUiThread {
                    resetForm()
                    Toast.makeText(this, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun resetForm() {
        binding.etNama.text.clear()
        binding.etNik.text.clear()
        binding.etKabupaten.text.clear()
        binding.etKecamatan.text.clear()
        binding.etDesa.text.clear()
        binding.etRt.text.clear()
        binding.etRw.text.clear()
        binding.rbLaki.isChecked = false
        binding.rbPerempuan.isChecked = false
        binding.spinnerStatus.setSelection(0)
    }
}