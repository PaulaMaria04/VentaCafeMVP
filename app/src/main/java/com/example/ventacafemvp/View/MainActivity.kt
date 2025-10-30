package com.example.coffeemvp.mvp.main

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.coffeemvp.R
import com.example.coffeemvp.mvp.detail.DetailActivity

class MainActivity : AppCompatActivity(), MainContract.View {

    private lateinit var spinner: Spinner
    private lateinit var btnVerDetalles: Button
    private val presenter = MainPresenter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.spinnerCafes)
        btnVerDetalles = findViewById(R.id.btnVerDetalle)
        presenter.attachView(this)

        setupUI()
        presenter.cargarCafes()
    }

    private fun setupUI() {
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                presenter.onCafeSeleccionado(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnVerDetalles.setOnClickListener {
            presenter.onBotonVerDetallesClicked()
        }
    }

    override fun mostrarCafesEnSpinner(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    override fun navegarADetalle(cafeId: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("CAFE_ID", cafeId)
        startActivity(intent)
    }

    override fun onDestroy() {
        presenter.detachView()
        super.onDestroy()
    }
}
