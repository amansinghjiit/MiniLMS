package services;

import models.*;

public class CourseService {
    private static Course[] courses = new Course[50];
    private static int courseCount = 0;

    public static void addCourse(String courseName, String instructorUsername) {
        courses[courseCount++] = new Course(courseName, instructorUsername);
    }

    public static void assignCourseToStudent(String courseName, Student student) {
        if (student.courseCount < 10) {
            student.assignedCourses[student.courseCount++] = courseName;
            System.out.println("Course assigned to student successfully");
        } else {
            System.out.println("Student reached maximum course limit");
        }
    }

    public static void listCourses() {
        System.out.println("\nAll Courses:");
        if (courseCount == 0) {
            System.out.println("No courses available");
        } else {
            for (int i = 0; i < courseCount; i++) {
                System.out.println((i + 1) + ") " + courses[i].name + " by " + courses[i].instructorUsername);
            }
        }
    }

    public static Course findCourseByName(String name) {
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].name.equals(name)) return courses[i];
        }
        return null;
    }
}
