package models;

import java.util.HashSet;
import java.util.Set;

public class Student extends User {
    private Set<String> enrolledCourseIds = new HashSet<>();

    public Student(String username, String password, String fullName) {
        super(username, password, fullName);
    }

    public boolean enroll(String courseId) {
        return enrolledCourseIds.add(courseId); // false if already enrolled
    }

    public Set<String> getEnrolledCourseIds() {
        return enrolledCourseIds;
    }
}
