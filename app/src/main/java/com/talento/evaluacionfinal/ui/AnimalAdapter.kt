package com.talento.evaluacionfinal.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.talento.evaluacionfinal.db.AnimalEntity
import com.talento.evaluacionfinal.databinding.ItemAnimalBinding

class AnimalAdapter(
    private val onClick: (AnimalEntity) -> Unit
) : ListAdapter<AnimalEntity, AnimalAdapter.AnimalViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val binding = ItemAnimalBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AnimalViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class AnimalViewHolder(
        private val binding: ItemAnimalBinding,
        private val onClick: (AnimalEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: AnimalEntity) = with(binding) {
            animalName.text = item.nombre
            animalSpecies.text = item.especie
            animalHabitat.text = item.habitat
            animalDiet.text = item.dieta
            animalImage.load(item.imagen)
            root.setOnClickListener { onClick(item) }
        }
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<AnimalEntity>() {
            override fun areItemsTheSame(oldItem: AnimalEntity, newItem: AnimalEntity): Boolean = oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: AnimalEntity, newItem: AnimalEntity): Boolean = oldItem == newItem
        }
    }
}
