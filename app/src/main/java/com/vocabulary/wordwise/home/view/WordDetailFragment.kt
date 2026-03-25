package com.vocabulary.wordwise.home.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.google.android.gms.ads.AdRequest
import com.vocabulary.wordwise.databinding.FragmentWordDetailBinding
import com.vocabulary.wordwise.sharecard.ShareCardGenerator
import com.vocabulary.wordwise.sharecard.ShareCardGenerator.copyToClipboard

class WordDetailFragment : Fragment() {

    lateinit var binding: FragmentWordDetailBinding
    private var title = ""
    private var meaning = ""
    private var example = ""
    private var image = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWordDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adRequest = AdRequest.Builder().build()
        binding.adView.loadAd(adRequest)
        
        title = arguments?.getString(WORD_TITLE) ?: ""
        meaning = arguments?.getString(WORD_MEANING) ?: ""
        example = arguments?.getString(WORD_EXAMPLE) ?: ""
        image = arguments?.getString(WORD_IMAGE) ?: ""

        binding.toolbar.title = title
        binding.txtMeaning.text = meaning
        binding.txtExample.text = example

        Glide.with(requireContext())
            .load(image)
            .into(binding.wordImage)

        binding.toolbar.setNavigationOnClickListener { findNavController().popBackStack() }

        binding.shareButton.setOnClickListener {
            val bitmap = ShareCardGenerator.generateBitmap(
                requireContext(),
                word = title,
                meaning = meaning,
                example = example
            )
            val uri = ShareCardGenerator.saveBitmap(requireContext(), bitmap)
            ShareCardGenerator.shareAnywhere(requireContext(), uri)
        }

        binding.copyButton.setOnClickListener {
            val textToCopy = """
        $title

        Meaning:
        $meaning

        Example:
        $example

        — WordWise
    """.trimIndent()
            copyToClipboard(requireContext(), textToCopy)
        }


    }

    companion object {
        const val WORD_TITLE = "word_title"
        const val WORD_MEANING = "word_meaning"
        const val WORD_EXAMPLE = "word_example"
        const val WORD_IMAGE = "word_image"
    }

}