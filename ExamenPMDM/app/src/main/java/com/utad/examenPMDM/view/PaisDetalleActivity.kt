package com.utad.examenPMDM.view


import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.utad.examenPMDM.databinding.ActivityPaisDetalleBinding
import com.utad.examenPMDM.viewmodel.PaisDetalleViewModel

class PaisDetalleActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPaisDetalleBinding
    private val viewModel: PaisDetalleViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaisDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val paisId = intent.getIntExtra("PAIS_ID", -1)
        if (paisId != -1) {
            viewModel.fetchPaisDetalle(paisId)
        }

        viewModel.pais.observe(this) { pais ->
            binding.apply {
                paisTextView.text = pais.capital
                flagsTextView.text = "{pais.capital}"
                descripcionTextView.text = pais.population
                Glide.with(this@PaisDetalleActivity).load(pais.image).into(imagenImageView)
            }
        }
    }
}