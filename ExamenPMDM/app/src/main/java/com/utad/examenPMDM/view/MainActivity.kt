package com.utad.examenPMDM.view

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.utad.examenPMDM.R
import com.utad.examenPMDM.adapter.Adapter
import com.utad.examenPMDM.databinding.ActivityMainBinding
import com.utad.examenPMDM.viewmodel.MainViewModel


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private val adapter = Adapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        viewModel.pais.observe(this) { pais ->
            adapter.submitList(pais)
        }

        viewModel.fetchPais("europa")
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.title) {
            R.capital.menu_europa -> {
                viewModel.fetchPais("europa")
                true
            }
            R.capital.menu_america -> {
                viewModel.fetchPais("america")
                true
            }
            R.capital.menu_asia -> {
                viewModel.fetchPais("asia")
                true
            }
            R.capital.menu_africa -> {
                viewModel.fetchPais("africa")
                true
            }

            R.capital.menu_oceania -> {
                viewModel.fetchPais("oceania")
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}