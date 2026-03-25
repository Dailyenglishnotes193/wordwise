package com.vocabulary.wordwise.confusewords.view

import android.os.Build
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.gms.ads.AdRequest
import com.vocabulary.wordwise.R
import com.vocabulary.wordwise.confusewords.network.WordItem
import com.vocabulary.wordwise.databinding.FragmentConfusingWordsBinding
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class ConfusingWordsFragment : Fragment() {

    lateinit var binding: FragmentConfusingWordsBinding

    lateinit var adapter: ConfusingWordsAdapter

    private var wordList : ArrayList<WordItem>? = null


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentConfusingWordsBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        wordList = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getParcelableArrayList("word_list", WordItem::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getParcelableArrayList("word_list")
        }

        binding.toolbar.title = getString(R.string.CONFUSING_WORDS)

        val adRequest = AdRequest.Builder().build()
        binding.adView.loadAd(adRequest)

        binding.toolbar.title = getString(R.string.CONFUSING_WORDS)

        adapter = ConfusingWordsAdapter()
        adapter.addData(wordList)
        binding.recyclerConfusing.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerConfusing.adapter = adapter

        binding.toolbar.setNavigationOnClickListener { findNavController().popBackStack() }
    }

    companion object {
        const val WORD_LIST ="word_list"
    }
}