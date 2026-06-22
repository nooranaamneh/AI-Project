package project1;

import java.util.ArrayList;

public class Student {

    private int studentId;
    private ArrayList<String> courses;

    public Student(int studentId) {
        this.studentId = studentId;
        this.courses = new ArrayList<>();
    }

    public void addCourse(String courseCode) {
        courses.add(courseCode);
    }

    public int getStudentId() {
        return studentId;
    }

    public ArrayList<String> getCourses() {
        return courses;
    }
}