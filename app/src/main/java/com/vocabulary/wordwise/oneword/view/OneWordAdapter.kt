package com.vocabulary.wordwise.oneword.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.vocabulary.wordwise.databinding.ItemOneWordBinding
import com.vocabulary.wordwise.oneword.network.OneWordData
import com.vocabulary.wordwise.titlelist.network.WordData

class OneWordAdapter :RecyclerView.Adapter<OneWordAdapter.OneWordViewHolder>() {

    var list = ArrayList<OneWordData>()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OneWordViewHolder {
        val view = ItemOneWordBinding.inflate(
            LayoutInflater.from(parent.context),parent,false
        )
        return OneWordViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: OneWordViewHolder,
        position: Int
    ) {
        holder.bindView(position)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    inner class OneWordViewHolder(private val itemBinding: ItemOneWordBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {
        fun bindView(position: Int) {
            val item = list[position]
            itemBinding.titleWord.text = item.word
            itemBinding.titleMeaning.text = item.meaning
        }
    }

    fun addData(data : List<OneWordData>){
        list.addAll(data)
    }
}