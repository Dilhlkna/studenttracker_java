package main;

import model.Course;
import model.Student;
import service.TrackerService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        TrackerService trackerService = new TrackerService();

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add student");
            System.out.println("2. Add course");
            System.out.println("3. Assign grade");
            System.out.println("4. Show student GPA");
            System.out.println("5. Show top-3 students");
            System.out.println("6. Course analytics");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            try {

                int choice =
                        Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Enter ID: ");
                        int id =
                                Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter group: ");
                        String group = scanner.nextLine();

                        Student student =
                                new Student(id, name, group);

                        trackerService.addStudent(student);

                        break;

                    case 2:

                        System.out.print("Enter course code: ");
                        String code = scanner.nextLine();

                        System.out.print("Enter course name: ");
                        String courseName = scanner.nextLine();

                        Course course =
                                new Course(code, courseName);

                        trackerService.addCourse(course);

                        break;

                    case 3:

                        System.out.print("Enter student ID: ");
                        int studentId =
                                Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter course code: ");
                        String courseCode =
                                scanner.nextLine();

                        System.out.print("Enter score: ");
                        int score =
                                Integer.parseInt(scanner.nextLine());

                        trackerService.assignGrade(
                                studentId,
                                courseCode,
                                score
                        );

                        break;

                    case 4:

                        System.out.print("Enter student ID: ");
                        int gpaId =
                                Integer.parseInt(scanner.nextLine());

                        double gpa =
                                trackerService.getStudentGpa(gpaId);

                        System.out.println(
                                "Student GPA: " + gpa
                        );

                        break;

                    case 5:

                        trackerService.showTop3Students();

                        break;

                    case 6:

                        trackerService.showCourseAnalytics();

                        break;

                    case 7:

                        System.out.println("Program finished.");
                        return;

                    default:

                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}

