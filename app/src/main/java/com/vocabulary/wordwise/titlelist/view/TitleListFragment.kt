package com.vocabulary.wordwise.titlelist.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.vocabulary.wordwise.R
import com.vocabulary.wordwise.databinding.FragmentTitleListBinding
import com.vocabulary.wordwise.titlelist.viewmodel.TitleListViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TitleListFragment : Fragment() {

    lateinit var binding: FragmentTitleListBinding

    private lateinit var adapter: TitleListAdapter

    private val viewModel : TitleListViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTitleListBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.progressBar.isVisible = true
        viewModel.loadIdiomData()

        viewModel.idiomData.observe(viewLifecycleOwner){
            binding.progressBar.isVisible = false

            adapter = TitleListAdapter(requireContext())
            adapter.addData(it.idioms)
            binding.recyclerViewList.layoutManager = LinearLayoutManager(requireContext())
            binding.recyclerViewList.adapter = adapter
        }
    }
}