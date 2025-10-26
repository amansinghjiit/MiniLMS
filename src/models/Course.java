package models;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Course {
    private String id;
    private String name;
    private String instructorUsername;
    private Set<String> enrolledStudents = new HashSet<>();
    private List<Assignment> assignments = new ArrayList<>();

    public Course(String id, String name, String instructorUsername) {
        this.id = id;
        this.name = name;
        this.instructorUsername = instructorUsername;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getInstructorUsername() { return instructorUsername; }

    public boolean enrollStudent(String studentUsername) {
        return enrolledStudents.add(studentUsername);
    }

    public Set<String> getEnrolledStudents() { return enrolledStudents; }

    public List<Assignment> getAssignments() { return assignments; }

    public void addAssignment(Assignment a) { assignments.add(a); }

    @Override
    public String toString() {
        return id + " | " + name + " | Instructor: " + instructorUsername + " | Enrolled: " + enrolledStudents.size();
    }
}
