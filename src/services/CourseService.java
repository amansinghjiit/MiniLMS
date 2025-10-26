package services;

import models.*;
import java.util.*;

public class CourseService {
    private Map<String, Course> coursesById = new HashMap<>();
    private int nextCourseId = 1;

    // Create course; prevents duplicate course name for same instructor
    public Optional<Course> createCourse(String name, String instructorUsername) {
        for (Course c : coursesById.values()) {
            if (c.getName().equalsIgnoreCase(name) && c.getInstructorUsername().equals(instructorUsername)) {
                return Optional.empty();
            }
        }
        String id = "C" + (nextCourseId++);
        Course c = new Course(id, name, instructorUsername);
        coursesById.put(id, c);
        return Optional.of(c);
    }

    public List<Course> listAllCourses() {
        return new ArrayList<>(coursesById.values());
    }

    public Optional<Course> findById(String id) {
        return Optional.ofNullable(coursesById.get(id));
    }

    public boolean enrollStudent(String courseId, String studentUsername) {
        Course c = coursesById.get(courseId);
        if (c == null) return false;
        return c.enrollStudent(studentUsername);
    }

    // add assignment object to course
    public boolean addAssignmentToCourse(String courseId, Assignment assignment) {
        Course c = coursesById.get(courseId);
        if (c == null) return false;
        c.addAssignment(assignment);
        return true;
    }
}
