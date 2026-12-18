package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Map;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student {
    private String studentId;
    private String name;
    private String email;
    private double gpa;
    private int age;
    private List <Course> enrolledCourses;
    
    // Constructor with required fields
    public Student(String studentId, String name, String email) {this(studentId, name, email, 0.0, 18);}

    public Student(String studentId, String name, String email, double gpa) {this(studentId, name, email, gpa, 18);}

    public Student(String studentId, String name, String email, int age) {this(studentId, name, email, 0.0, age);}

    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa, int age) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.enrolledCourses = new  <Course> ArrayList();
        setGpa(gpa);
        setAge(age);
    }
    
    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public double getGpa() {
        return gpa;
    }

    public List getEnrolledCourses() {
        return List.copyOf(enrolledCourses);
    }
    
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if (age >= 16 && age <= 100) {this.age = age;}
        else {throw new IllegalArgumentException("Age must be between 16 and 100");}
    }
    
    // Validate email format
    public boolean isValidEmail() {
        return email != null && email.contains("@") && email.contains(".") && email.endsWith("@school.edu");
    }

    public boolean isValidAge() {
        return this.age >= 16 && this.age <=100;
    }
    
    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f, age='%d'}", 
                studentId, name, email, gpa, age);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    public void enrollInCourse(Course course) {
        if(course != null && !enrolledCourses.contains(course)){
            enrolledCourses.add(course);
        }
    }

    public boolean dropCourse(String courseId){
        return enrolledCourses.removeIf(
            course -> course.getCourseId().equals(courseId)
        );
    }

    public int getTotalCredits() {
        return enrolledCourses.stream()
                .mapToInt(Course::getCredits)
                .sum();
    }

    public void calculateGpa(Map<Course, String> grades) {
        if(grades == null || grades.isEmpty()) {
            throw new IllegalArgumentException("There is no grades yet");
        }

        double totalCredits = grades.keySet()
        .stream()
        .mapToInt(Course::getCredits)
        .sum();

        double weightedPoints = grades
        .entrySet()
        .stream()
        .mapToDouble(entry -> gradePoints(entry.getValue()) * entry.getKey().getCredits())
        .sum();

        setGpa(weightedPoints / totalCredits);        
    }

    public Double gradePoints(String Grade) {
        Map<String, Double> gradePoints = Map.of(
            "A", 4.0,
            "B", 3.0,
            "C", 2.0,
            "D", 1.0,
            "F", 0.0
        );
        if(Grade == null || !gradePoints.containsKey(Grade)) {
            throw new IllegalArgumentException();
        }
        return gradePoints.get(Grade);
    }


}
