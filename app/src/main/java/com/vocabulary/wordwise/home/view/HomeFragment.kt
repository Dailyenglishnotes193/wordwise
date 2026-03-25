package com.vocabulary.wordwise.home.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.gms.ads.AdRequest
import com.vocabulary.wordwise.R
import com.vocabulary.wordwise.databinding.FragmentHomeBinding
import com.vocabulary.wordwise.home.network.Category
import com.vocabulary.wordwise.home.network.WordOfTheDay
import com.vocabulary.wordwise.home.viewmodel.HomeViewModel
import com.vocabulary.wordwise.titlelist.view.TitleListFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() , ItemClickListener {

    lateinit var binding: FragmentHomeBinding
    private lateinit var adapter: CategoryListAdapter

    private val viewModel : HomeViewModel by viewModels()
    lateinit var word : WordOfTheDay
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adRequest = AdRequest.Builder().build()
        binding.adView.loadAd(adRequest)

        binding.progressBar.isVisible = true
        viewModel.loadData()

        viewModel.data.observe(viewLifecycleOwner){
            updateUI(it.wordOfTheDay)
            word = it.wordOfTheDay
            binding.progressBar.isVisible = false
            adapter = CategoryListAdapter(requireContext())
            adapter.addData(it.categories)
            adapter.setItemClickListener(this)
            binding.recyclerCategories.layoutManager = LinearLayoutManager(requireContext())
            binding.recyclerCategories.adapter = adapter

        }

        binding.btnExample.setOnClickListener {
            val bundle = Bundle()
            bundle.putString(WordDetailFragment.WORD_TITLE,word.word)
            bundle.putString(WordDetailFragment.WORD_MEANING,word.meaning)
            bundle.putString(WordDetailFragment.WORD_EXAMPLE,word.example)
            bundle.putString(WordDetailFragment.WORD_IMAGE,word.image)

            findNavController().navigate(R.id.action_home_to_word_detail,bundle)
        }


    }

    private fun updateUI(data : WordOfTheDay){
        binding.txtWord.text = data.word
        binding.txtMeaning.text = data.meaning
    }

    override fun onItemClick(item: Category) {
        val bundle = Bundle()
        bundle.putInt(TitleListFragment.ITEM_ID,item.id)
        bundle.putString(TitleListFragment.TITLE, item.title)
        when(item.id){
            1 -> { findNavController().navigate(R.id.action_home_confusing_title,bundle) }
            5,6 -> {
                findNavController().navigate(R.id.action_home_to_one_word,bundle)
            }
            else -> {
                findNavController().navigate(R.id.action_home_to_title_list,bundle)
            }
        }
    }
}