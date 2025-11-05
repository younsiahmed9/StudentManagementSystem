package model;

import java.io.Serializable;

public class Student implements Serializable { // ← Add this
    private static final long serialVersionUID = 1L; // ← Add this

    private int id;
    private String name;
    private String email;
    private String course;
    private int semester;
    private double gpa;

    public Student() {
        // Default constructor
    }

    public Student(int id, String name, String email, String course, int semester, double gpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.semester = semester;
        this.gpa = gpa;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s', email='%s', course='%s', semester=%d, gpa=%.2f}",
                id, name, email, course, semester, gpa);
    }
}