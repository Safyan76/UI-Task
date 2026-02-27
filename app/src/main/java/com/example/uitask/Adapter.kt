package com.example.uitask

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class Adapter(private val datalist: ArrayList<DataClass>): RecyclerView.Adapter<Adapter.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_layout, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentItem = datalist[position]
        holder.rvImage.setImageResource(currentItem.dataimage)
        holder.rvTitle.text = currentItem.datatitle
        holder.rvSubtitle.text = currentItem.datasubtitle
        holder.rvBgcolor.setCardBackgroundColor(currentItem.bgcolor)
    }

    override fun getItemCount(): Int {
        return datalist.size
    }

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val rvImage: ImageView = itemView.findViewById<ImageView>(R.id.Tracker)
        val rvTitle: TextView = itemView.findViewById<TextView>(R.id.title)
        var rvSubtitle: TextView = itemView.findViewById<TextView>(R.id.subtitle)
        val rvBgcolor: CardView = itemView.findViewById(R.id.cardview7)
    }
}