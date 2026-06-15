// CartAdapter.kt
package com.example.lab

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val cartItems: MutableList<CartItem>,
    private val onItemChanged: (CartItem, Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productImage: ImageView = itemView.findViewById(R.id.productImage)
        val productTitle: TextView = itemView.findViewById(R.id.productTitle)
        val productPrice: TextView = itemView.findViewById(R.id.productPrice)
        val productQuantity: TextView = itemView.findViewById(R.id.productQuantity)
        val increaseButton: TextView = itemView.findViewById(R.id.increaseButton)
        val decreaseButton: TextView = itemView.findViewById(R.id.decreaseButton)
        val removeButton: TextView = itemView.findViewById(R.id.removeButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]

        holder.productImage.setImageResource(item.imageResId)
        holder.productTitle.text = item.title
        holder.productPrice.text = "${item.price} x ${item.quantity}"
        holder.productQuantity.text = item.quantity.toString()

        holder.increaseButton.setOnClickListener {
            item.quantity++
            CartManager.updateItem(item)
            holder.productQuantity.text = item.quantity.toString()
            holder.productPrice.text = "${item.price} x ${item.quantity}"
            onItemChanged(item, position)
        }

        holder.decreaseButton.setOnClickListener {
            if (item.quantity > 1) {
                item.quantity--
                CartManager.updateItem(item)
                holder.productQuantity.text = item.quantity.toString()
                holder.productPrice.text = "${item.price} x ${item.quantity}"
                onItemChanged(item, position)
            }
        }

        holder.removeButton.setOnClickListener {
            CartManager.removeItem(item)
            cartItems.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, cartItems.size)
            onItemChanged(item, position)
        }
    }

    override fun getItemCount(): Int = cartItems.size
}