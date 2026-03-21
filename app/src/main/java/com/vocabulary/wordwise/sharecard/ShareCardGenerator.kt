package com.vocabulary.wordwise.sharecard

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.widget.Toast
import androidx.core.content.FileProvider
import com.vocabulary.wordwise.databinding.ShareCardLayoutBinding
import java.io.File
import java.io.FileOutputStream

object ShareCardGenerator {

    fun generateBitmap(
        context: Context,
        word: String,
        meaning: String,
        example: String
    ): Bitmap {

        val inflater = LayoutInflater.from(context)
        val binding = ShareCardLayoutBinding.inflate(inflater)

        binding.tvWord.text = word
        binding.tvMeaning.text = meaning
        binding.tvExample.text = example

        val view = binding.root

        // Force exact size for Instagram Story
        val width = 1080
        val height = 1920

        view.measure(
            View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(height, View.MeasureSpec.EXACTLY)
        )
        view.layout(0, 0, width, height)

        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        view.draw(canvas)

        return bitmap
    }

    fun saveBitmap(context: Context, bitmap: Bitmap): Uri {
        val file = File(context.cacheDir, "wordwise_story.png")

        FileOutputStream(file).use {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
        }

        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            file
        )
    }

    fun shareAnywhere(context: Context, uri: Uri) {
        val intent = Intent(Intent.ACTION_SEND)
        intent.type = "image/png"
        intent.putExtra(Intent.EXTRA_STREAM, uri)
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)

        val chooser = Intent.createChooser(intent, "Share via")
        context.startActivity(chooser)
    }

    fun copyToClipboard(context: Context, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

        val clip = ClipData.newPlainText("WordWise", text)
        clipboard.setPrimaryClip(clip)

        Toast.makeText(context, "Copied to clipboard", Toast.LENGTH_SHORT).show()
    }
}