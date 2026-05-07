package oop5.arraylist;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private String firstName;
    private String lastName;
    private String studentId;

    private List<Course> courses = new ArrayList<Course>();


    public Student(String firstName, String lastName, String studentId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.studentId = studentId;
    }


    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public List<Course> getCourses() {
        return courses;
    }
    
    public void addCourses(Course course) {
        courses.add(course);
    }

    public static void printDetail(Student student) {
        if (student != null) {
            System.out.printf("student detail: %s - %s %s\n", student.getStudentId(),
                    student.getFirstName(), student.getLastName());
        } else {
            System.out.println("student not found");
        }
    }
}
