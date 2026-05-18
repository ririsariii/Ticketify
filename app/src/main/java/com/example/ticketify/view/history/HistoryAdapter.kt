package com.example.ticketify.view.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ticketify.databinding.ListItemHistoryBinding
import com.example.ticketify.model.ModelDatabase
import com.example.ticketify.utils.FunctionHelper.rupiahFormat

class HistoryAdapter(var modelDatabase: MutableList<ModelDatabase>) :
    RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    fun setDataAdapter(items: List<ModelDatabase>) {
        modelDatabase.clear()
        modelDatabase.addAll(items)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ListItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = modelDatabase[position]

        when (data.keberangkatan) {
            "Jakarta" -> holder.binding.tvKode1.text = "JKT"
            "Semarang" -> holder.binding.tvKode1.text = "SRG"
            "Surabaya" -> holder.binding.tvKode1.text = "SUB"
            "Bali" -> holder.binding.tvKode1.text = "DPS"
        }

        when (data.tujuan) {
            "Jakarta" -> holder.binding.tvKode2.text = "JKT"
            "Semarang" -> holder.binding.tvKode2.text = "SRG"
            "Surabaya" -> holder.binding.tvKode2.text = "SUB"
            "Bali" -> holder.binding.tvKode2.text = "DPS"
        }

        holder.binding.tvKelas.text = data.kelas
        holder.binding.tvDate.text = data.tanggal
        holder.binding.tvNama.text = data.namaPenumpang
        holder.binding.tvKeberangkatan.text = data.keberangkatan
        holder.binding.tvTujuan.text = data.tujuan
        holder.binding.tvHargaTiket.text = rupiahFormat(data.hargaTiket)
    }

    override fun getItemCount(): Int {
        return modelDatabase.size
    }

    inner class ViewHolder(val binding: ListItemHistoryBinding) : RecyclerView.ViewHolder(binding.root)

    fun setSwipeRemove(position: Int): ModelDatabase {
        return modelDatabase.removeAt(position)
    }
}
