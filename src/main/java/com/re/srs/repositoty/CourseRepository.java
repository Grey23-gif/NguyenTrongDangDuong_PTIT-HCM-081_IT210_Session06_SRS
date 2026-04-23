package com.re.srs.repositoty;

import com.re.srs.model.Course;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private List<Course> courseList = new ArrayList<>();

    public CourseRepository() {
        courseList.add(new Course(1, "ENG-BASIC", "English Basic",
                "Lộ trình nền tảng cho người mới bắt đầu", "Nguyễn Minh Anh",
                "3 tháng", "Beginner", 3000000,
                LocalDate.of(2026, 5, 10), 0, false));

        courseList.add(new Course(2, "TOEIC-500", "TOEIC 500+",
                "Lộ trình luyện nền tảng TOEIC", "Trần Thu Hà",
                "4 tháng", "Intermediate", 4500000,
                LocalDate.of(2026, 5, 15), 12, false));

        courseList.add(new Course(3, "IELTS-6.5", "IELTS 6.5",
                "Lộ trình nâng band IELTS toàn diện", "Lê Hoàng Nam",
                "5 tháng", "Advanced", 6500000,
                LocalDate.of(2026, 6, 1), 20, true));

        courseList.add(new Course(4, "COMM-INT", "English Communication",
                "Luyện phản xạ giao tiếp thực tế", "Phạm Khánh Linh",
                "2.5 tháng", "Intermediate", 3800000,
                LocalDate.of(2026, 5, 20), 0, false));

        courseList.add(new Course(5, "BUS-ENG", "Business English",
                "Tiếng Anh công sở và thuyết trình", "Đỗ Quang Huy",
                "3.5 tháng", "Advanced", 5500000,
                LocalDate.of(2026, 6, 10), 8, false));
    }

    public List<Course> getAllCourse() {
        return courseList;
    }

    public Course findCourseById(int id) {
        Course findCourse = courseList.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);

        return findCourse;
    }

    public Course findByCode(String code) {
        return courseList.stream()
                .filter(c -> c.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElse(null);
    }

    public void update(Course updatedCourse) {
        for (int i = 0; i < courseList.size(); i++) {
            if (courseList.get(i).getId() == (updatedCourse.getId())) {
                courseList.set(i, updatedCourse);
                break;
            }
        }
    }

    public boolean deleteById(int id) {
        return courseList.removeIf(c -> c.getId() == (id));
    }
}
