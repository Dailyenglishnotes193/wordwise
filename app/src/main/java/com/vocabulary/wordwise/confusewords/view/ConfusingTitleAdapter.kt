package com.vocabulary.wordwise.confusewords.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.vocabulary.wordwise.confusewords.network.ConfusingWordSet
import com.vocabulary.wordwise.databinding.ItemListBinding

class ConfusingTitleAdapter : RecyclerView.Adapter<ConfusingTitleAdapter.ConfusingTitleViewHolder>() {
    var list = ArrayList<ConfusingWordSet>()
    private lateinit var clickListener: ItemClickListener

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ConfusingTitleViewHolder {
        val view = ItemListBinding.inflate(
            LayoutInflater.from(parent.context),parent,false
        )
        return ConfusingTitleViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ConfusingTitleViewHolder,
        position: Int
    ) {
        holder.bindView(position)
    }

    override fun getItemCount(): Int {
        return  list.size
    }

    inner class ConfusingTitleViewHolder(private val itemBinding: ItemListBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {
        fun bindView(position: Int) {
            val item = list[position]
            itemBinding.txtTitle.text = item.category

            itemBinding.root.setOnClickListener { clickListener.onItemClick(item.items) }
        }
    }

    fun addData(data : List<ConfusingWordSet>){
        list.addAll(data)
    }

    fun setItemClickListener(clickListener : ItemClickListener){
        this.clickListener = clickListener
    }
}