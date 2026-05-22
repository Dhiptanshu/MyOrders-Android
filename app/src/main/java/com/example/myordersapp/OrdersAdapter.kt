package com.example.myordersapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myordersapp.databinding.ItemOrderBinding

class OrdersAdapter(private val orders: List<Order>) : RecyclerView.Adapter<OrdersAdapter.OrderViewHolder>() {

    class OrderViewHolder(val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orders[position]
        with(holder.binding) {
            tvVehicleName.text = order.vehicleName
            tvOrderDetails.text = "${order.date}, ${order.time} | Order ID: #${order.id}"
            tvPickupAddress.text = order.pickupAddress
            tvDropAddress.text = order.dropAddress
            tvPrice.text = "₹ ${order.price}"

            // Show CANCELLED badge for ALL cancelled orders
            if (order.status == OrderStatus.CANCELLED) {
                tvStatus.visibility = View.VISIBLE
                tvStatus.text = "CANCELLED"
            } else {
                tvStatus.visibility = View.GONE
            }
        }
    }

    override fun getItemCount() = orders.size
}
