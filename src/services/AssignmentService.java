package services;

import models.*;

public class AssignmentService {

    public void assignCourseToStudent(String studentUsername, String courseTitle, UserService userService) {
        Student s = userService.findStudentByUsername(studentUsername);

        if (s != null) {
            if (s.courseCount < s.assignedCourses.length) {
                for (int i = 0; i < s.courseCount; i++) {
                    if (s.assignedCourses[i] != null && s.assignedCourses[i].equalsIgnoreCase(courseTitle)) {
                        System.out.println("Student already assigned to this course");
                        return;
                    }
                }
                s.assignedCourses[s.courseCount++] = courseTitle;
                System.out.println("Course '" + courseTitle + "' assigned successfully to " + s.username);
            } else {
                System.out.println("Cannot assign more courses, limit reached");
            }
        } else {
            System.out.println("Student not found");
        }
    }
}
