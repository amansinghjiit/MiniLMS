package models;

public class Assignment {
    public String courseTitle;
    public int assignedToStudentId;

    public Assignment(String courseTitle, int assignedToStudentId) {
        this.courseTitle = courseTitle;
        this.assignedToStudentId = assignedToStudentId;
    }
}
