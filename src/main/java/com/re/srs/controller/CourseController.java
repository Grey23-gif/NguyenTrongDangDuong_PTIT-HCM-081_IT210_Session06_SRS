package com.re.srs.controller;

import com.re.srs.model.Course;
import com.re.srs.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/course")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/list")
    public String showCourseList(
            @RequestParam(name = "level", defaultValue = "ALL") String level,
            @RequestParam(name = "maxPrice", defaultValue = "999999999") double maxPrice,
            Model model) {

        List<Course> courses = courseService.getFilteredCourses(level, maxPrice);

        model.addAttribute("courses", courses);
        model.addAttribute("selectedLevel", level);
        model.addAttribute("selectedMaxPrice", maxPrice);

        if (courses.isEmpty()) {
            model.addAttribute("message", "Hiện chưa có lớp học phù hợp với trình độ này");
        }

        return "course/list";
    }

    @GetMapping("/detail/{code}")
    public String showCourseDetail(@PathVariable("code") String code, Model model) {
        Course course = courseService.getCourseByCode(code);
        model.addAttribute("course", course);
        return "course/detail";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Course course = courseService.getCourseById(id);
        model.addAttribute("course", course);
        return "course/edit";
    }

    @PostMapping("/update")
    public String updateCourse(@ModelAttribute("course") Course course,
                               RedirectAttributes redirectAttributes) {
        courseService.updateCourse(course.getId(), course.getPrice(), course.getStartDate());
        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật khóa học thành công");
        return "redirect:/course/list";
    }

    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") int id,
                               RedirectAttributes redirectAttributes) {
        boolean deleted = courseService.deleteCourse(id);
        if (deleted) {
            redirectAttributes.addFlashAttribute("successMessage", "Hủy khóa học thành công");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Không thể hủy khóa học đã có học viên đăng ký");
        }
        return "redirect:/course/list";
    }
}
