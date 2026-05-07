package oop5.arraylist;

import java.util.ArrayList;
import java.util.List;

public class Main {

    static void main() {
        Student student1 = new Student("John", "Doe", "001");
        Student student2 = new Student("James", "Bond", "007");
        //1

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);

        //2
        School schoolX = new School();
        schoolX.addStudent(student1);
        schoolX.addStudent(student2);
        schoolX.printAllStudents();

        //3
        Student.printDetail(schoolX.getStudentByStudentId("001"));
        Student.printDetail(schoolX.getStudentByStudentId("002"));
        Student.printDetail(schoolX.getStudentByStudentId("007"));

        schoolX.removeStudent(schoolX.getStudentByStudentId("001"));
        schoolX.removeStudent(schoolX.getStudentByStudentId("002"));

        System.out.println("all student now:");
        schoolX.printAllStudents();

        //bonus

        Course course1 = new Course("math", "teacher x", 101);
        Course course2 = new Course("java", "Dominic", 404);
        student2.addCourses(course1);
        student2.addCourses(course2);

        String id = "007";
        List<Course> coursesOfStudent = schoolX.getCoursesByStudentId(id);

        System.out.printf("courses of student id %s:\n", id);
        coursesOfStudent.forEach(System.out::println);
//        for (Course course : coursesOfStudent) {
//            System.out.printf("%s by %s in room %d\n", course.getCourseName(), course.getLecturer(), course.getRoom());
//        }


    }
}
