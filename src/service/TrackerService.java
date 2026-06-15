package service;

import model.Course;
import model.Grade;
import model.Student;

import java.util.*;

public class TrackerService {

    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private List<Grade> grades = new ArrayList<>();

    private Map<Integer, Student> studentMap = new HashMap<>();


    public void addStudent(Student student) {
        students.add(student);
        studentMap.put(student.getId(), student);

        System.out.println("Student added successfully.");
    }


    public void addCourse(Course course) {
        courses.add(course);

        System.out.println("Course added successfully.");
    }


    public void assignGrade(int studentId, String courseCode, int score) {

        if (score < 0 || score > 100) {
            System.out.println("Invalid score. Score must be between 0 and 100.");
            return;
        }

        Student student = studentMap.get(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        Course foundCourse = null;

        for (Course course : courses) {
            if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                foundCourse = course;
                break;
            }
        }

        if (foundCourse == null) {
            System.out.println("Course not found.");
            return;
        }

        Grade grade = new Grade(student, foundCourse, score);
        grades.add(grade);

        System.out.println("Grade assigned successfully.");
    }


    public double getStudentGpa(int studentId) {

        int total = 0;
        int count = 0;

        for (Grade grade : grades) {
            if (grade.getStudent().getId() == studentId) {
                total += grade.getScore();
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return (double) total / count;
    }


    public void showTop3Students() {

        List<Student> sortedStudents = new ArrayList<>(students);

        sortedStudents.sort((s1, s2) ->
                Double.compare(
                        getStudentGpa(s2.getId()),
                        getStudentGpa(s1.getId())
                )
        );

        int limit = Math.min(3, sortedStudents.size());

        for (int i = 0; i < limit; i++) {

            Student student = sortedStudents.get(i);

            System.out.println(
                    (i + 1) + ". " +
                            student.getName() +
                            " GPA: " +
                            getStudentGpa(student.getId())
            );
        }
    }


    public void showCourseAnalytics() {

        for (Course course : courses) {

            int total = 0;
            int count = 0;

            for (Grade grade : grades) {

                if (grade.getCourse()
                        .getCourseCode()
                        .equals(course.getCourseCode())) {

                    total += grade.getScore();
                    count++;
                }
            }

            double average = count == 0
                    ? 0
                    : (double) total / count;

            System.out.println(
                    course.getCourseName()
                            + " average score: "
                            + average
            );
        }
    }
}
