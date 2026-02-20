package com.example.apidummyjson

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {

    private lateinit var btnFetch: Button
    private lateinit var rvProducts: RecyclerView
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnFetch = findViewById(R.id.btnFetch)
        rvProducts = findViewById(R.id.rvProducts)

        adapter = ProductAdapter(this)
        rvProducts.layoutManager = LinearLayoutManager(this)
        rvProducts.adapter = adapter

        btnFetch.setOnClickListener { recupererProduits() }
    }

    private fun recupererProduits() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = RetrofitClient.api.getProducts()
                withContext(Dispatchers.Main) {
                    adapter.submitList(response.products)
                }
            } catch (e: Exception) {
            }
        }
    }
}
