package com.vocabulary.wordwise.confusewords.view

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
import com.vocabulary.wordwise.confusewords.network.WordItem
import com.vocabulary.wordwise.confusewords.viewmodel.ConfusingWordsViewModel
import com.vocabulary.wordwise.databinding.FragmentConfusingWordsTitleBinding
import com.vocabulary.wordwise.titlelist.view.TitleListFragment.Companion.ITEM_ID
import com.vocabulary.wordwise.titlelist.view.TitleListFragment.Companion.TITLE
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class ConfusingWordsTitleFragment : Fragment(), ItemClickListener {

    lateinit var binding: FragmentConfusingWordsTitleBinding
    private lateinit var adapter: ConfusingTitleAdapter

    private val viewModel : ConfusingWordsViewModel by viewModels()

    private var itemId : Int = 0
    private var title : String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
       binding = FragmentConfusingWordsTitleBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        itemId = arguments?.getInt(ITEM_ID) ?: 0
        title = arguments?.getString(TITLE) ?: ""

        binding.toolbar.title = title

        val adRequest = AdRequest.Builder().build()
        binding.adView.loadAd(adRequest)

        binding.progressBar.isVisible = true
        viewModel.loadConfusingData()

        viewModel.confusingWordsData.observe(viewLifecycleOwner){
            binding.progressBar.isVisible = false
            adapter = ConfusingTitleAdapter()
            adapter.addData(it.confusing)
            adapter.setItemClickListener(this)
            binding.recyclerConfusing.layoutManager = LinearLayoutManager(requireContext())
            binding.recyclerConfusing.adapter = adapter
        }

        binding.toolbar.setNavigationOnClickListener { findNavController().popBackStack() }

    }

    override fun onItemClick(data: ArrayList<WordItem>) {
        val bundle = Bundle().apply {
            putParcelableArrayList(ConfusingWordsFragment.WORD_LIST, ArrayList(data))
        }

        findNavController().navigate(com.vocabulary.wordwise.R.id.action_confusing_title_to_data,bundle)
    }

}