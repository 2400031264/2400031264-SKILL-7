package com.klu.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.model.Course;

public interface CourseRepo extends JpaRepository<Course, Long> {

    List<Course> findByTitleContainingIgnoreCase(String title);
}
