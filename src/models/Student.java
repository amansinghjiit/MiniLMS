package models;

public class Student extends User {
    public String[] assignedCourses = new String[10];
    public int courseCount = 0;

    public Student(String username, String password) {
        super(username, password, "student");
    }

    public void viewCourses() {
        System.out.println("\n--- Assigned Courses ---");
        if (courseCount == 0) {
            System.out.println("No courses assigned yet.");
        } else {
            for (int i = 0; i < courseCount; i++) {
                System.out.println((i + 1) + ") " + assignedCourses[i]);
            }
        }
    }
}
