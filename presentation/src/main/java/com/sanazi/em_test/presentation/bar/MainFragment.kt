package com.sanazi.em_test.presentation.bar

import com.sanazi.domain.model.Course

class MainFragment : ListFragment(){
    override fun listFilter(courses: List<Course>): List<Course> {
        return courses
    }
}

