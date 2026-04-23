package com.re.srs.service;

import com.re.srs.model.Course;
import com.re.srs.repositoty.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getFilteredCourses(String level, double maxPrice) {
        return courseRepository.getAllCourse().stream()
                .filter(c -> level.equalsIgnoreCase("ALL") || c.getLevel().equalsIgnoreCase(level))
                .filter(c -> c.getPrice() <= maxPrice)
                .toList();
    }

    public Course getCourseByCode(String code) {
        return courseRepository.findByCode(code);
    }

    public Course getCourseById(int id) {
        return courseRepository.findCourseById(id);
    }

    public void updateCourse(int id, double price, LocalDate startDate) {
        Course course = courseRepository.findCourseById(id);
        if (course != null) {
            course.setPrice(price);
            course.setStartDate(startDate);
            courseRepository.update(course);
        }
    }

    public boolean deleteCourse(int id) {
        Course course = courseRepository.findCourseById(id);
        if (course != null && course.getStudentCount() == 0) {
            return courseRepository.deleteById(id);
        }
        return false;
    }
}