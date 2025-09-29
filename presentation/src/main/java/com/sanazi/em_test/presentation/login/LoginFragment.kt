package com.sanazi.em_test.presentation.login

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.sanazi.em_test.presentation.BrowserIntent
import com.sanazi.em_test.R

class LoginFragment : Fragment(R.layout.input) {
    private val viewModel: LoginViewModel by viewModels()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.button).setOnClickListener {
            viewModel.login(view, findNavController())
        }
        view.findViewById<ImageButton>(R.id.vkButton).setOnClickListener {
            BrowserIntent(view.context).openUrlInBrowser("https://vk.com/")
        }
        view.findViewById<ImageButton>(R.id.okButton).setOnClickListener {
            BrowserIntent(view.context).openUrlInBrowser("https://ok.ru/")
        }
    }
}

