package com.example.apidummyjson

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(private val context: Context) : RecyclerView.Adapter<ProductAdapter.VH>() {

    private var items: List<Product> = emptyList()

    fun submitList(list: List<Product>) {
        items = list
        notifyDataSetChanged()
    }

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvTitle: TextView = v.findViewById(R.id.tvTitle)
        val tvPriceRating: TextView = v.findViewById(R.id.tvPriceRating)
        val reviewsContainer: LinearLayout = v.findViewById(R.id.reviewsContainer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return VH(v)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val p = items[position]

        holder.tvTitle.text = "${p.title} (ID: ${p.id})"
        holder.tvPriceRating.text = "Prix: ${p.price} $ | Rating produit: ${p.rating}"

        holder.reviewsContainer.removeAllViews()
        val bonsAvis = p.reviews.filter { it.rating > 3 }

        if (bonsAvis.isEmpty()) {
            holder.reviewsContainer.addView(makeText("Aucun avis avec note > 3"))
        } else {
            bonsAvis.forEach { avis ->
                holder.reviewsContainer.addView(
                    makeText("• ${avis.reviewerName} — ${avis.rating}/5")
                )
                holder.reviewsContainer.addView(
                    makeText("  ${avis.comment}")
                )
            }
        }
    }

    private fun makeText(t: String): TextView {
        return TextView(context).apply {
            text = t
            textSize = 13f
            setPadding(0, 2, 0, 8)
        }
    }
}
