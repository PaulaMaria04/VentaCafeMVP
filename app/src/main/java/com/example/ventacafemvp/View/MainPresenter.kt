package com.example.coffeemvp.mvp.main

import com.example.coffeemvp.model.CafeRepository

class MainPresenter : MainContract.Presenter {

    private var view: MainContract.View? = null
    private val repository = CafeRepository()
    private var cafeSeleccionadoId: Int = 0

    override fun attachView(view: MainContract.View) {
        this.view = view
    }

    override fun detachView() {
        this.view = null
    }

    override fun cargarCafes() {
        val nombres = repository.obtenerVariedadesDeCafe().map { it.nombre }
        view?.mostrarCafesEnSpinner(nombres)
        cafeSeleccionadoId = repository.obtenerVariedadesDeCafe().firstOrNull()?.id ?: 0
    }

    override fun onCafeSeleccionado(pos: Int) {
        val cafe = repository.obtenerVariedadesDeCafe().getOrNull(pos)
        cafeSeleccionadoId = cafe?.id ?: 0
    }

    override fun onBotonVerDetallesClicked() {
        if (cafeSeleccionadoId != 0) {
            view?.navegarADetalle(cafeSeleccionadoId)
        }
    }
}
