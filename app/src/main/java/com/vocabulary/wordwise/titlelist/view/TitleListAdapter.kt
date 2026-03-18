package com.vocabulary.wordwise.titlelist.view

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.vocabulary.wordwise.databinding.ItemListBinding
import com.vocabulary.wordwise.titlelist.network.WordData

class TitleListAdapter(val context: Context) :
    RecyclerView.Adapter<TitleListAdapter.TitleListViewHolder>(){

        private lateinit var clickListener: TitleClickListener

    var list = ArrayList<WordData>()
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TitleListViewHolder {
        val view = ItemListBinding.inflate(
            LayoutInflater.from(parent.context),parent,false
        )
        return TitleListViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TitleListViewHolder,
        position: Int
    ) {
        holder.bindView(position)
    }

    override fun getItemCount(): Int {
        return  list.size
    }

    inner class TitleListViewHolder(private val itemBinding: ItemListBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {
        fun bindView(position: Int) {
            val item = list[position]
            itemBinding.txtTitle.text = item.title

            itemBinding.root.setOnClickListener { clickListener.onItemClick(item) }
        }
    }

    fun addData(data : List<WordData>){
        list.addAll(data)
    }

    fun setItemClickListener(clickListener : TitleClickListener){
        this.clickListener = clickListener
    }
}