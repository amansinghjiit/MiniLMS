package models;

public class Instructor extends User {
    public String[] createdCourses = new String[10];
    public int courseCount = 0;

    public Instructor(String username, String password) {
        super(username, password, "instructor");
    }

    public void createCourse(String courseName) {
        if (courseCount < 10) {
            createdCourses[courseCount++] = courseName;
            System.out.println("Course created successfully!");
        } else {
            System.out.println("You have reached course limit!");
        }
    }
}
