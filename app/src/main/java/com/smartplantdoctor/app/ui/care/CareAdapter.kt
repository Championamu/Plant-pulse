package com.smartplantdoctor.app.ui.care

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.smartplantdoctor.app.data.CareTip
import com.smartplantdoctor.app.databinding.ItemCareTipBinding

class CareAdapter : RecyclerView.Adapter<CareAdapter.ViewHolder>() {

    private val items = mutableListOf<CareTip>()

    fun submit(list: List<CareTip>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCareTipBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val tip = items[position]
        holder.binding.textTitle.text = tip.title
        holder.binding.textBody.text = tip.body
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(val binding: ItemCareTipBinding) : RecyclerView.ViewHolder(binding.root)
}
