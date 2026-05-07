package oop6.setAndMap;

import java.util.*;

public class School {
    private Map<String, Student> students = new HashMap<>();

    public Collection<Student> getStudents() {
        return students.values();
    }

    public void printAllStudents() {
        for (Student student : students.values()) {
            System.out.printf("%s - %s %s\n", student.getStudentId(), student.getFirstName(), student.getLastName());
        }
    }

    public Student getStudentByStudentId(String id) {
        return students.get(id);
    }


    void addStudent(Student newStudent) {
        students.put(newStudent.getStudentId(), newStudent);
    }

    void removeStudent(String id) {
        students.remove(id);
    }

    List<Course> getCoursesByStudentId(String id) {
        Student student = getStudentByStudentId(id);
        if (student != null) {
            return student.getCourses();
        }
        return null;
    }
}
