package oop5.arraylist;

import java.util.ArrayList;
import java.util.List;

public class School {
    private List<Student> students = new ArrayList<>();

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void printAllStudents() {
        for (Student student : students) {
            System.out.printf("%s - %s %s\n", student.getStudentId(), student.getFirstName(), student.getLastName());
        }
    }

    public Student getStudentByStudentId(String id) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }


    void addStudent(Student newStudent) {
        students.add(newStudent);
    }

    void removeStudent(Student student) {
        students.remove(student);
    }

    List<Course> getCoursesByStudentId(String id) {
        Student student = getStudentByStudentId(id);
        if (student != null) {
            return student.getCourses();
        }
        return null;
    }
}
