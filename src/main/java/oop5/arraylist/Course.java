package oop5.arraylist;

public class Course {

    private String courseName;
    private String lecturer;
    private int room;


    public Course(String courseName, String lecturer, int room) {
        this.courseName = courseName;
        this.lecturer = lecturer;
        this.room = room;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getLecturer() {
        return lecturer;
    }

    public void setLecturer(String lecturer) {
        this.lecturer = lecturer;
    }

    public int getRoom() {
        return room;
    }

    public void setRoom(int room) {
        this.room = room;
    }

    @Override
    public String toString() {
        return String.format("%s by %s in room %d", this.getCourseName(), this.getLecturer(), this.getRoom());
    }
}
