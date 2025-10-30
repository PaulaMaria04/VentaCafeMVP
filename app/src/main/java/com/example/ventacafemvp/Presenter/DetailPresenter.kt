package com.example.coffeemvp.mvp.detail

import com.example.coffeemvp.model.CafeRepository
import com.example.coffeemvp.model.VariedadCafe
import java.text.NumberFormat
import java.util.*

class DetailPresenter : DetailContract.Presenter {

    private var view: DetailContract.View? = null
    private val repository = CafeRepository()
    private lateinit var cafe: VariedadCafe

    override fun attachView(view: DetailContract.View) {
        this.view = view
    }

    override fun detachView() {
        this.view = null
    }

    override fun cargarCafe(cafeId: Int) {
        val cafeEncontrado = repository.obtenerVariedadesDeCafe().find { it.id == cafeId }
        if (cafeEncontrado != null) {
            cafe = cafeEncontrado
            view?.mostrarDetalles(cafe)
            view?.ocultarError()
            view?.mostrarTotal("$0.00")
        } else {
            view?.mostrarError("Café no encontrado.")
        }
    }

    override fun onCantidadCambiada(cantidadTexto: String) {
        if (cantidadTexto.isEmpty()) {
            view?.mostrarTotal("$0.00")
            view?.ocultarError()
            return
        }

        val cantidad = cantidadTexto.toIntOrNull()
        if (cantidad == null || cantidad <= 0) {
            view?.mostrarError("Ingrese una cantidad válida.")
            view?.mostrarTotal("$0.00")
            return
        }

        if (cantidad > cafe.stock) {
            view?.mostrarError("Stock insuficiente. Máximo: ${cafe.stock}")
            view?.mostrarTotal("$0.00")
            return
        }

        view?.ocultarError()
        val total = cafe.precio * cantidad
        val formato = NumberFormat.getCurrencyInstance(Locale("es", "MX"))
        view?.mostrarTotal(formato.format(total))
    }
}
