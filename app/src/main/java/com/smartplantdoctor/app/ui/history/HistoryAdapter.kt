package com.smartplantdoctor.app.ui.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.smartplantdoctor.app.data.db.DiagnosisEntity
import com.smartplantdoctor.app.databinding.ItemHistoryBinding
import com.smartplantdoctor.app.util.ImageUtils
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HistoryAdapter(
    private val onClick: (DiagnosisEntity) -> Unit,
    private val onDelete: (DiagnosisEntity) -> Unit
) : RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    private val items = mutableListOf<DiagnosisEntity>()

    fun submit(list: List<DiagnosisEntity>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHistoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.textPlant.text = item.plant
        holder.binding.textDisease.text = item.disease
        holder.binding.textDate.text = formatDate(item.createdAt)

        runCatching {
            ImageUtils.decodeSampled(File(item.imagePath).readBytes(), 256)
        }.onSuccess { holder.binding.thumb.setImageBitmap(it) }

        holder.binding.root.setOnClickListener { onClick(item) }
        holder.binding.btnDelete.setOnClickListener { onDelete(item) }
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(val binding: ItemHistoryBinding) : RecyclerView.ViewHolder(binding.root)

    private fun formatDate(timestamp: Long): String =
        SimpleDateFormat("MMM d, yyyy 'at' h:mm a", Locale.getDefault()).format(Date(timestamp))
}
