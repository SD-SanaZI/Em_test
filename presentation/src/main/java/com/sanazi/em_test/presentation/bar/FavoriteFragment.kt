package com.sanazi.em_test.presentation.bar

import com.sanazi.domain.model.Course

class FavoriteFragment: ListFragment(){
    override fun listFilter(courses: List<Course>): List<Course> {
        return courses.filter { it.hasLike }
    }
}