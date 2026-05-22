package com.example.myordersapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myordersapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupBottomNav()
    }

    private fun setupRecyclerView() {
        val dummyData = listOf(
            Order("ORD12345", "Four Wheeler", "05 Feb", "4:46 PM", 229.0, "741, Gumanwara", "00, Main Rd, Shivaji Nagar, Jhansi, Uttar Pradesh 284001, India", OrderStatus.CANCELLED),
            Order("ORD12346", "Four Wheeler", "05 Feb", "4:46 PM", 229.0, "741, Gumanwara", "00, Main Rd, Shivaji Nagar, Jhansi, Uttar Pradesh 284001, India", OrderStatus.CANCELLED),
            Order("ORD12347", "Four Wheeler", "05 Feb", "4:46 PM", 1515.0, "332, Gumanwara", "GC72+GGV, Kamrari, Madhya Pradesh 475661, India", OrderStatus.CANCELLED),
            Order("ORD12348", "Four Wheeler", "05 Feb", "4:46 PM", 1634.0, "332, Gumanwara", "GC72+GGV, Kamrari, Madhya Pradesh 475661, India", OrderStatus.COMPLETED)
        )

        binding.recyclerViewOrders.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewOrders.adapter = OrdersAdapter(dummyData)
    }

    private fun setupBottomNav() {
        binding.bottomNavigation.selectedItemId = R.id.nav_orders
    }
}
