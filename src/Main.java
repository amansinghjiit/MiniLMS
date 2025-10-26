import models.*;
import services.*;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static UserService userService = new UserService();
    private static CourseService courseService = new CourseService();
    private static AssignmentService assignmentService = new AssignmentService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedDemoData();
        System.out.println("=== MiniLMS CLI ===");
        boolean running = true;
        while (running) {
            System.out.println("\n-- Main Menu --");
            System.out.println("1) Register Student");
            System.out.println("2) Register Instructor");
            System.out.println("3) Login");
            System.out.println("4) List Courses");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": registerStudent(); break;
                case "2": registerInstructor(); break;
                case "3": login(); break;
                case "4": listCourses(); break;
                case "0": running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
        System.out.println("Goodbye!");
        scanner.close();
    }

    private static void registerStudent() {
        System.out.print("username: "); String u = scanner.nextLine().trim();
        System.out.print("password: "); String p = scanner.nextLine().trim();
        System.out.print("full name: "); String f = scanner.nextLine().trim();
        if (u.isEmpty() || p.isEmpty()) { System.out.println("username/password cannot be empty"); return; }
        boolean ok = userService.registerStudent(u, p, f);
        System.out.println(ok ? "Student registered." : "Username already exists.");
    }

    private static void registerInstructor() {
        System.out.print("username: "); String u = scanner.nextLine().trim();
        System.out.print("password: "); String p = scanner.nextLine().trim();
        System.out.print("full name: "); String f = scanner.nextLine().trim();
        if (u.isEmpty() || p.isEmpty()) { System.out.println("username/password cannot be empty"); return; }
        boolean ok = userService.registerInstructor(u, p, f);
        System.out.println(ok ? "Instructor registered." : "Username already exists.");
    }

    private static void login() {
        System.out.print("username: "); String u = scanner.nextLine().trim();
        System.out.print("password: "); String p = scanner.nextLine().trim();
        Optional<User> opt = userService.login(u, p);
        if (!opt.isPresent()) { System.out.println("Invalid credentials."); return; }
        User user = opt.get();
        if (user instanceof Instructor) instructorMenu((Instructor) user);
        else if (user instanceof Student) studentMenu((Student) user);
    }

    private static void listCourses() {
        List<Course> all = courseService.listAllCourses();
        if (all.isEmpty()) { System.out.println("No courses yet."); return; }
        System.out.println("Courses:");
        for (Course c : all) {
            System.out.println(c.toString());
        }
    }

    // Instructor flow
    private static void instructorMenu(Instructor inst) {
        System.out.println("\nHello Instructor " + inst.getFullName());
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Instructor Menu --");
            System.out.println("1) Create Course");
            System.out.println("2) View My Courses");
            System.out.println("3) Add Assignment to Course");
            System.out.println("4) View Submissions for a Course Assignment");
            System.out.println("0) Logout");
            System.out.print("Choose: ");
            String ch = scanner.nextLine().trim();
            switch (ch) {
                case "1": createCourse(inst); break;
                case "2": viewInstructorCourses(inst); break;
                case "3": addAssignmentToCourse(inst); break;
                case "4": viewSubmissions(inst); break;
                case "0": back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void createCourse(Instructor inst) {
        System.out.print("Course name: "); String name = scanner.nextLine().trim();
        if (name.isEmpty()) { System.out.println("Name empty."); return; }
        Optional<Course> c = courseService.createCourse(name, inst.getUsername());
        System.out.println(c.isPresent() ? "Course created: " + c.get().getId() : "Course with same name already exists for you.");
    }

    private static void viewInstructorCourses(Instructor inst) {
        List<Course> all = courseService.listAllCourses();
        boolean found = false;
        for (Course c : all) {
            if (c.getInstructorUsername().equals(inst.getUsername())) {
                found = true;
                System.out.printf("%s | %s | Enrolled: %d | Assignments: %d\n",
                        c.getId(), c.getName(), c.getEnrolledStudents().size(), c.getAssignments().size());
            }
        }
        if (!found) System.out.println("You have no courses.");
    }

    private static void addAssignmentToCourse(Instructor inst) {
        System.out.print("Enter your course ID: "); String cid = scanner.nextLine().trim();
        Optional<Course> oc = courseService.findById(cid);
        if (!oc.isPresent()) { System.out.println("Course not found."); return; }
        Course course = oc.get();
        if (!course.getInstructorUsername().equals(inst.getUsername())) {
            System.out.println("You are not the instructor of this course.");
            return;
        }
        System.out.print("Assignment title: "); String title = scanner.nextLine().trim();
        System.out.print("Assignment description: "); String desc = scanner.nextLine().trim();
        Assignment a = assignmentService.createAssignment(title, desc);
        course.addAssignment(a);
        System.out.println("Assignment added with id: " + a.getId());
    }

    private static void viewSubmissions(Instructor inst) {
        System.out.print("Enter course ID: "); String cid = scanner.nextLine().trim();
        Optional<Course> oc = courseService.findById(cid);
        if (!oc.isPresent()) { System.out.println("Course not found."); return; }
        Course course = oc.get();
        if (!course.getInstructorUsername().equals(inst.getUsername())) {
            System.out.println("You are not the instructor of this course.");
            return;
        }
        if (course.getAssignments().isEmpty()) {
            System.out.println("No assignments in this course.");
            return;
        }
        System.out.println("Assignments:");
        for (Assignment a : course.getAssignments()) {
            System.out.printf("%s | %s\n", a.getId(), a.getTitle());
        }
        System.out.print("Enter assignment id to view submissions: ");
        String aid = scanner.nextLine().trim();
        Assignment target = null;
        for (Assignment a : course.getAssignments()) if (a.getId().equals(aid)) { target = a; break; }
        if (target == null) { System.out.println("Assignment not found."); return; }
        target.getSubmissions().forEach((student, sub) -> {
            System.out.println("Student: " + student + " | Submitted at: " + sub.time);
            System.out.println(" -> " + sub.text);
        });
    }

    // Student flow
    private static void studentMenu(Student s) {
        System.out.println("\nHello Student " + s.getFullName());
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Student Menu --");
            System.out.println("1) Enroll in Course");
            System.out.println("2) View My Enrollments");
            System.out.println("3) Upload Assignment Submission");
            System.out.println("0) Logout");
            System.out.print("Choose: ");
            String ch = scanner.nextLine().trim();
            switch (ch) {
                case "1": studentEnroll(s); break;
                case "2": viewStudentEnrollments(s); break;
                case "3": uploadSubmission(s); break;
                case "0": back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void studentEnroll(Student s) {
        listCourses();
        System.out.print("Enter course ID to enroll: "); String cid = scanner.nextLine().trim();
        Optional<Course> oc = courseService.findById(cid);
        if (!oc.isPresent()) { System.out.println("Course not found."); return; }
        boolean already = s.getEnrolledCourseIds().contains(cid);
        if (already) { System.out.println("Already enrolled."); return; }
        boolean courseEnrollOk = courseService.enrollStudent(cid, s.getUsername());
        if (courseEnrollOk) {
            s.enroll(cid);
            System.out.println("Enrolled successfully.");
        } else {
            System.out.println("Enrollment failed.");
        }
    }

    private static void viewStudentEnrollments(Student s) {
        if (s.getEnrolledCourseIds().isEmpty()) {
            System.out.println("Not enrolled in any course.");
            return;
        }
        System.out.println("Your courses:");
        for (String cid : s.getEnrolledCourseIds()) {
            Optional<Course> oc = courseService.findById(cid);
            oc.ifPresent(c -> System.out.printf("%s | %s | Instructor: %s\n", c.getId(), c.getName(), c.getInstructorUsername()));
        }
    }

    private static void uploadSubmission(Student s) {
        viewStudentEnrollments(s);
        System.out.print("Enter course ID to submit for: "); String cid = scanner.nextLine().trim();
        Optional<Course> oc = courseService.findById(cid);
        if (!oc.isPresent()) { System.out.println("Course not found."); return; }
        Course course = oc.get();
        if (!course.getEnrolledStudents().contains(s.getUsername())) {
            System.out.println("You are not enrolled in this course.");
            return;
        }
        if (course.getAssignments().isEmpty()) { System.out.println("No assignments in this course."); return; }
        System.out.println("Assignments:");
        for (Assignment a : course.getAssignments()) {
            System.out.printf("%s | %s\n", a.getId(), a.getTitle());
        }
        System.out.print("Enter assignment id: "); String aid = scanner.nextLine().trim();
        Assignment target = null;
        for (Assignment a : course.getAssignments()) if (a.getId().equals(aid)) { target = a; break; }
        if (target == null) { System.out.println("Assignment not found."); return; }
        System.out.println("Paste your submission text (single line):");
        String text = scanner.nextLine().trim();
        boolean ok = assignmentService.submitAssignment(target, s.getUsername(), text);
        System.out.println(ok ? "Submitted." : "Submission failed.");
    }

    // seed some demo data
    private static void seedDemoData() {
        userService.registerInstructor("inst1", "pass", "Prof Alice");
        userService.registerStudent("stud1", "pass", "Bob Student");
        Optional<Course> c = courseService.createCourse("Intro to Java", "inst1");
        c.ifPresent(course -> {
            Assignment a = assignmentService.createAssignment("HW1", "Write a short Java program.");
            course.addAssignment(a);
        });
    }
}
