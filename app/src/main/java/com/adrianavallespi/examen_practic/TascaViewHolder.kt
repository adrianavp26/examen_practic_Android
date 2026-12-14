package com.adrianavallespi.examen_practic

import android.graphics.Color
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TascaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    private val tvTitol: TextView = itemView.findViewById(R.id.titol )
    private val tvCategoria: TextView = itemView.findViewById(R.id.categoria )
    private val tvData: TextView = itemView.findViewById(R.id.data )
    private val tvEstat: TextView = itemView.findViewById(R.id.estat )


    fun renderitza(tasca: com.adrianavallespi.examen_practic.Tasca) {
        tvTitol.text = tasca.nom
        tvCategoria.text = tasca.categoria
        tvData.text = "${tasca.categoria.nom} · ${tasca.data}"
        tvEstat.text = tasca.estat
        when (tasca.estat) {
            is Estat.Finalitzada -> {
                tvEstat.text = "Finalitzada"
                tvEstat.setTextColor(Color.parseColor("#1B5E20")) // verde
                itemView.alpha = 1f
            }
            is Estat.EnCurs -> {
                tvEstat.text = "En curs"
                tvEstat.setTextColor(Color.parseColor("#1565C0")) // azul
                itemView.alpha = 0.5f // apagada
            }
            is Estat.NoComencada -> {
                tvEstat.text = "Reservat"
                tvEstat.setTextColor(Color.parseColor("#A84E00")) // naranja
                itemView.alpha = 1f
            }
        }

    }

}