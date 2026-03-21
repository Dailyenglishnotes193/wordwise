package com.vocabulary.wordwise.confusewords.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.vocabulary.wordwise.confusewords.network.WordItem
import com.vocabulary.wordwise.databinding.ItemConfusingWordsBinding
import com.vocabulary.wordwise.utils.TextUtils

class ConfusingWordsAdapter() : RecyclerView.Adapter<ConfusingWordsAdapter.ConfusingWordsViewHolder>() {

    var list = ArrayList<WordItem>()
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ConfusingWordsViewHolder {
        val view = ItemConfusingWordsBinding.inflate(
            LayoutInflater.from(parent.context),parent,false
        )
        return ConfusingWordsViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ConfusingWordsViewHolder,
        position: Int
    ) {
        holder.bindView(position)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    inner class ConfusingWordsViewHolder(private val itemBinding: ItemConfusingWordsBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {
        fun bindView(position: Int) {
            val item = list[position]
            itemBinding.titleWord.text = item.title
            itemBinding.titleMeaning.text = TextUtils.boldFirstWord(item.meaning)
            itemBinding.titleExample.text = TextUtils.boldFirstWord(item.example)
        }
    }

    fun addData(list: ArrayList<WordItem>?){
        if (list != null) {
            this.list = list
        }
    }
}