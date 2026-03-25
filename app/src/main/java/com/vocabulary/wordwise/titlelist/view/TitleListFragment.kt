package com.vocabulary.wordwise.titlelist.view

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
import com.vocabulary.wordwise.databinding.FragmentTitleListBinding
import com.vocabulary.wordwise.home.view.WordDetailFragment
import com.vocabulary.wordwise.titlelist.network.WordData
import com.vocabulary.wordwise.titlelist.viewmodel.TitleListViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TitleListFragment : Fragment(), TitleClickListener {

    lateinit var binding: FragmentTitleListBinding

    private lateinit var adapter: TitleListAdapter

    private val viewModel : TitleListViewModel by viewModels()

    private var itemId : Int = 0
    private var title : String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTitleListBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adRequest = AdRequest.Builder().build()
        binding.adView.loadAd(adRequest)

        itemId = arguments?.getInt(ITEM_ID) ?: 0
        title = arguments?.getString(TITLE) ?: ""
        binding.toolbar.title = title
        binding.progressBar.isVisible = true

        binding.toolbar.setNavigationOnClickListener {
            findNavController().popBackStack()
        }
        viewModel.loadTitleData(itemId)

        viewModel.idiomData.observe(viewLifecycleOwner){
            updateAdapter()
            adapter.addData(it.idioms)
        }

        viewModel.corporateData.observe(viewLifecycleOwner){
            updateAdapter()
            adapter.addData(it.corporate)
        }

        viewModel.advancedData.observe(viewLifecycleOwner){
            updateAdapter()
            adapter.addData(it.advanced)
        }

        viewModel.alphabetData.observe(viewLifecycleOwner){
            updateAdapter()
            adapter.addData(it.alphabet)
        }
    }

    private fun updateAdapter(){
        binding.progressBar.isVisible = false

        adapter = TitleListAdapter()
        adapter.setItemClickListener(this)
        binding.recyclerViewList.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewList.adapter = adapter
    }

    override fun onItemClick(data: WordData) {
        val bundle = Bundle()
        bundle.putString(WordDetailFragment.WORD_TITLE,data.title)
        bundle.putString(WordDetailFragment.WORD_MEANING,data.meaning)
        bundle.putString(WordDetailFragment.WORD_EXAMPLE,data.example)
        bundle.putString(WordDetailFragment.WORD_IMAGE,data.image)

        findNavController().navigate(com.vocabulary.wordwise.R.id.action_title_to_detail,bundle)
    }

    companion object {
        const val ITEM_ID = "item_id"
        const val TITLE = "title"
    }
}