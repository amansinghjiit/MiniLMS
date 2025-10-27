import java.util.Scanner;
import models.*;
import services.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        CourseService courseService = new CourseService();
        int choice;

        while (true) {
            System.out.println("\n-- Main Menu --");
            System.out.println("1) Register");
            System.out.println("2) Login");
            System.out.println("3) List Courses");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.println("\nRegister as:");
                System.out.println("1) Student");
                System.out.println("2) Instructor");
                System.out.print("Choose: ");
                int type = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter username: ");
                String username = sc.nextLine();
                System.out.print("Enter password: ");
                String password = sc.nextLine();

                if (type == 1) userService.register(username, password, "student");
                else if (type == 2) userService.register(username, password, "instructor");
                else System.out.println("Invalid choice");

            } else if (choice == 2) {
                System.out.print("Enter username: ");
                String username = sc.nextLine();
                System.out.print("Enter password: ");
                String password = sc.nextLine();

                User user = userService.login(username, password);
                if (user != null) {
                    if (user.role.equals("student")) studentMenu((Student) user, sc);
                    else if (user.role.equals("instructor")) instructorMenu((Instructor) user, userService, courseService, sc);
                } else {
                    System.out.println("Login failed. Invalid username or password");
                }

            } else if (choice == 3) {
                courseService.listCourses();

            } else if (choice == 0) {
                System.out.println("Goodbye");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }

    static void studentMenu(Student s, Scanner sc) {
        int ch;
        while (true) {
            System.out.println("\n-- Student Menu --");
            System.out.println("1) View Assigned Courses");
            System.out.println("0) Logout");
            System.out.print("Choose: ");
            ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) s.viewCourses();
            else if (ch == 0) break;
            else System.out.println("Invalid choice");
        }
    }

    static void instructorMenu(Instructor i, UserService userService, CourseService courseService, Scanner sc) {
        int ch;
        while (true) {
            System.out.println("\n-- Instructor Menu --");
            System.out.println("1) Create Course");
            System.out.println("2) Assign Course to Student");
            System.out.println("0) Logout");
            System.out.print("Choose: ");
            ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter course name: ");
                String cname = sc.nextLine();
                i.createCourse(cname);
                courseService.addCourse(cname, i.username);

            } else if (ch == 2) {
                System.out.print("Enter student username: ");
                String sname = sc.nextLine();
                System.out.print("Enter course name: ");
                String cname = sc.nextLine();

                User[] allUsers = userService.getAllUsers();
                boolean assigned = false;
                for (User u : allUsers) {
                    if (u == null) continue;
                    if (u.username.equals(sname) && u.role.equals("student")) {
                        Course c = courseService.findCourseByName(cname);
                        if (c != null) {
                            courseService.assignCourseToStudent(cname, (Student) u);
                            System.out.println("Course assigned successfully");
                        } else {
                            System.out.println("Course not found");
                        }
                        assigned = true;
                        break;
                    }
                }
                if (!assigned) {
                    System.out.println("Student not found");
                }

            } else if (ch == 0) break;
            else System.out.println("Invalid choice");
        }
    }
}
