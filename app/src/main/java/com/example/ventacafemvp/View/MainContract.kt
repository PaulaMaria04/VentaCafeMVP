package com.example.coffeemvp.mvp.main

interface MainContract {

    interface View {
        fun mostrarCafesEnSpinner(nombres: List<String>)
        fun navegarADetalle(cafeId: Int)
    }

    interface Presenter {
        fun attachView(view: View)
        fun detachView()
        fun cargarCafes()
        fun onCafeSeleccionado(pos: Int)
        fun onBotonVerDetallesClicked()
    }
}
