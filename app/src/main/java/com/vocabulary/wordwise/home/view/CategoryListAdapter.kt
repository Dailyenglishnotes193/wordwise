package com.vocabulary.wordwise.home.view

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.vocabulary.wordwise.databinding.ItemCategoryBinding
import com.vocabulary.wordwise.home.network.Category

class CategoryListAdapter(val context: Context) : RecyclerView.Adapter<CategoryListAdapter.CategoryListViewHolder>() {

    var list = ArrayList<Category>()

    private lateinit var itemClickListener: ItemClickListener

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CategoryListViewHolder {
        val view = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context),parent,false
        )
        return CategoryListViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CategoryListViewHolder,
        position: Int
    ) {
        holder.bindView(position)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    inner class CategoryListViewHolder(private val itemBinding: ItemCategoryBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {
        fun bindView(position: Int) {
            val item = list[position]
            itemBinding.txtCategory.text = item.title
            Glide.with(context)
                .load(item.image)
                .into(itemBinding.imgCategory)

            itemBinding.root.setOnClickListener { itemClickListener.onItemClick(item) }

        }
    }

    fun addData(data : List<Category>){
        list.addAll(data)
    }

    fun setItemClickListener(itemClickListener: ItemClickListener) {
        this.itemClickListener = itemClickListener
    }
}