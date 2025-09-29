package com.sanazi.em_test.presentation.bar

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sanazi.domain.model.Course
import com.sanazi.em_test.presentation.MyApplication
import com.sanazi.em_test.R
import com.sanazi.domain.UserRepository
import kotlinx.coroutines.launch
import javax.inject.Inject

abstract class ListFragment : Fragment(R.layout.main) {
    private lateinit var viewModel: ListViewModel
    @Inject lateinit var repository: UserRepository

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        (activity?.application as MyApplication).appComponent.inject(this)
        viewModel = ViewModelProvider(this,
            ListViewModel.provideFactory(repository, this)
        )[ListViewModel::class.java]
        val customAdapter = CustomAdapter(viewModel.dataset) { id, hasLike ->
            viewModel.setFavorite(id, hasLike)
        }
        val recyclerView: RecyclerView = view.findViewById(R.id.offerList)
        recyclerView.layoutManager = LinearLayoutManager(view.context)
        recyclerView.adapter = customAdapter
        lifecycleScope.launch {
            viewModel.update { listFilter(it) }
            customAdapter.notifyItemRangeInserted(0, viewModel.dataset.size)
        }
        view.findViewById<View>(R.id.sort_container).setOnClickListener {
            viewModel.sort()
            customAdapter.notifyItemRangeChanged(0, viewModel.dataset.size)
        }
    }

    abstract fun listFilter(courses: List<Course>): List<Course>
}

