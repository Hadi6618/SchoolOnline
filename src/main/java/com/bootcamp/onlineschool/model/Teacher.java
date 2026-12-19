package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Teacher extends User {

    private String department;
    private List <Course> coursesTaught;

    public Teacher(String teacherId, String name, String email, String department) {
        super(teacherId, name, email);

        this.department = department;
        coursesTaught = new ArrayList<>();
    }

    public String getDepartment() {
        return this.department;
    }

    public List getCoursesTaught() {
        return List.copyOf(coursesTaught);
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCoursesTaught(List CoursesTaught) {
        this.coursesTaught = List.copyOf(CoursesTaught);
    }

    @Override
    public String toString() {
        return super.toString() + String.format("[department=%s, coursesTaught=%s]",
         getDepartment(), getCoursesTaught());
    }

    @Override
    public String getRole() {
        return this.getClass().getSimpleName();
    }

    public void assignCourse(Course course) {
        if(course == null || coursesTaught.contains(course)) {
            throw new IllegalArgumentException("course must not be null or duplicate");
        }
        coursesTaught.add(course);
    }

    public boolean removeCourse(String courseId){
        return coursesTaught.removeIf(
            course -> course.getCourseId().equals(courseId)
        );
    }
}