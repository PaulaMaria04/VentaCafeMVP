package com.example.coffeemvp.mvp.detail

import com.example.coffeemvp.model.VariedadCafe

interface DetailContract {

    interface View {
        fun mostrarDetalles(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }

    interface Presenter {
        fun attachView(view: View)
        fun detachView()
        fun cargarCafe(cafeId: Int)
        fun onCantidadCambiada(cantidadTexto: String)
    }
}
