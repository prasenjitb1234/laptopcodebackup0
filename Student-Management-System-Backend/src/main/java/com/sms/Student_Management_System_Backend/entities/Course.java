package com.sms.Student_Management_System_Backend.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int courseId;

    @Column(nullable = false, unique = true)
    private String courseName;

    @Column(unique = true)
    private String courseCode;

    @Column
    private String courseDescription;

    @ManyToOne
    @JoinColumn(name = "deptId")
    @JsonBackReference("dept-courses")
    private Department department;

    @ManyToMany(mappedBy = "courses")
    @JsonBackReference("student-courses")
    private List<Student> students;

    // Getters, setters, constructors, toString()

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseDescription() {
        return courseDescription;
    }

    public void setCourseDescription(String courseDescription) {
        this.courseDescription = courseDescription;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public Course(int courseId, String courseName, String courseCode, String courseDescription,
                  Department department, List<Student> students) {
        super();
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.courseDescription = courseDescription;
        this.department = department;
        this.students = students;
    }

    public Course() {
        super();
    }
}
