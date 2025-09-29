package com.sanazi.em_test.presentation.bar

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sanazi.domain.model.Course
import com.sanazi.em_test.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CustomAdapter(
    val dataSet: MutableList<Course>,
    private val onFavoriteClick: suspend (id: Int, hasLike: Boolean) -> Unit
    ) :
    RecyclerView.Adapter<CustomAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val favorite: ImageView = view.findViewById(R.id.favorite)
        val offerRate: TextView = view.findViewById(R.id.offerRate)
        val offerDate: TextView = view.findViewById(R.id.offerDate)
        val offerTitle: TextView = view.findViewById(R.id.offerTitle)
        val offerText: TextView = view.findViewById(R.id.offerText)
        val offerPrise: TextView = view.findViewById(R.id.offerPrise)
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.offer_element, viewGroup, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        viewHolder.offerRate.text = dataSet[position].rate
        viewHolder.offerDate.text = dataSet[position].startDate
        viewHolder.offerTitle.text = dataSet[position].title
        viewHolder.offerText.text = dataSet[position].text
        viewHolder.offerPrise.text = viewHolder.itemView.resources.getString(R.string.price, dataSet[position].price)
        viewHolder.favorite.setImageResource(
            if (dataSet[position].hasLike) R.drawable.fill_favorite_icon else R.drawable.favorite_icon
        )
        viewHolder.favorite.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                onFavoriteClick.invoke(dataSet[position].id, !dataSet[position].hasLike)
                val index = dataSet.indexOfFirst { it.id == dataSet[position].id }
                if (index != -1){
                    val course = dataSet[index]
                    dataSet.removeAt(index)
                    dataSet.add(index, course.copy(hasLike = !course.hasLike))
                }
                withContext(Dispatchers.Main) {
                    viewHolder.favorite.setImageResource(
                        if (dataSet[position].hasLike) R.drawable.fill_favorite_icon else R.drawable.favorite_icon
                    )
                }
            }
        }
    }

    override fun getItemCount() = dataSet.size
}