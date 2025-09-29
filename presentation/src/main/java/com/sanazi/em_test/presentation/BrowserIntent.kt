package com.sanazi.em_test.presentation

import android.content.Context
import android.content.Intent
import android.net.Uri

class BrowserIntent(private val context: Context){
    fun openUrlInBrowser(url: String) {
        val intent = Intent(Intent.ACTION_VIEW)
        intent.data = Uri.parse(url)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        context.startActivity(intent)
    }
}