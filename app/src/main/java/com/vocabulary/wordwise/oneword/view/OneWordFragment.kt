package com.vocabulary.wordwise.oneword.view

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
import com.vocabulary.wordwise.databinding.FragmentOneWordBinding
import com.vocabulary.wordwise.oneword.viewmodel.OneWordViewModel
import com.vocabulary.wordwise.titlelist.view.TitleListFragment.Companion.ITEM_ID
import com.vocabulary.wordwise.titlelist.view.TitleListFragment.Companion.TITLE
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class OneWordFragment : Fragment() {

    lateinit var binding: FragmentOneWordBinding

    private lateinit var adapter: OneWordAdapter

    private val viewModel : OneWordViewModel by viewModels()

    private var itemId : Int = 0
    private var title : String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentOneWordBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adRequest = AdRequest.Builder().build()
        binding.adView.loadAd(adRequest)

        itemId = arguments?.getInt(ITEM_ID) ?: 0
        title = arguments?.getString(TITLE) ?: ""

        binding.toolbar.title = title
        binding.toolbar.setNavigationOnClickListener { findNavController().popBackStack() }

        binding.progressBar.isVisible = true
        viewModel.loadData(itemId)

        viewModel.fearData.observe(viewLifecycleOwner){
            updateAdapter()
            adapter.addData(it.fearVocab)
        }

        viewModel.groupData.observe(viewLifecycleOwner){
            updateAdapter()
            adapter.addData(it.groupVocab)
        }
    }

    private fun updateAdapter(){
        binding.progressBar.isVisible = false
        adapter = OneWordAdapter()
        binding.recyclerOneWord.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerOneWord.adapter = adapter
    }
}