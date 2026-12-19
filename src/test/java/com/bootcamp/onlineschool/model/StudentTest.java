package com.bootcamp.onlineschool.model;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu");
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
        assertEquals(18, student.getAge());
    }
    
    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());

        Student validStudent = new Student("STU002", "Jane Doe", "john.doe@school.edu");
        assertTrue(validStudent.isValidEmail());
        
        Student invalidStudent1 = new Student("STU002", "Jane Doe", "invalid-email");
        assertFalse(invalidStudent1.isValidEmail());

        Student inValStudent2 = new Student("STU002", "Jane Doe", "student@gmail.com");
        assertFalse(inValStudent2.isValidEmail());

        Student inValStudent3 = new Student("STU002", "Jane Doe", "student@school.com");
        assertFalse(inValStudent3.isValidEmail());
        
        Student inValidStudent4 = new Student("STU002", "Jane Doe", "john.doe@school.edu3");
        assertFalse(inValidStudent4.isValidEmail());

        Student inValidStudent5 = new Student("STU002", "Jane Doe", "");
        assertFalse(inValidStudent5.isValidEmail());

        Student inValidStudent6 = new Student("STU002", "Jane Doe", null);
        assertFalse(inValidStudent6.isValidEmail());
        
    }

    @Test
    @DisplayName("Should accept ages from 16 through 100")
    public void testValidAges() {assertTrue(student.isValidAge());}
    
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should set and get valid ages")
    public void testAgeSetterGetter() {
        student.setAge(16);
        assertEquals(16, student.getAge());

        student.setAge(50);
        assertEquals(50, student.getAge());

        student.setAge(100);
        assertEquals(100, student.getAge());
}
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }

    @Test
    @DisplayName("Should reject ages outside 16 through 100")
    public void testInvalidAges() {
        assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));

        }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }
    
    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        student.setAge(23);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
        assertTrue(result.contains("23"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu");
        Student student3 = new Student("STU002", "John Doe", "john@school.edu");
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }

    @Test
    @DisplayName("Should enroll a student in a course")
    public void testEnrollInCourse() {
        Course firstCourse = new Course("cs101", "programming", 5);
        Course expectedCourse = new Course("cs102", "math", 3);
        student.enrollInCourse(firstCourse);
        student.enrollInCourse(expectedCourse);
        List<Course> expectedCourses = List.of(firstCourse, expectedCourse);

        assertEquals(2, student.getEnrolledCourses().size());
        assertEquals(expectedCourses, student.getEnrolledCourses());
    }

    @Test
    @DisplayName("Should prevent duplicate course enrollment")
    public void testPreventDuplicateCourseEnrollment() {
        Course firstCourse = new Course("cs101", "programming", 5);
        Course duplicateCourse = new Course("cs101", "different title", 1);
        student.enrollInCourse(firstCourse);
        student.enrollInCourse(duplicateCourse);

        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(List.of(firstCourse), student.getEnrolledCourses());
    }

    @Test
    @DisplayName("Should drop an enrolled course")
    public void testDropCourse() {
        student.enrollInCourse(new Course("cs101", "programming", 5));

        assertTrue(student.dropCourse("cs101"));
        assertFalse(student.dropCourse("cs101"));
    }

    @Test
    @DisplayName("Should return false when dropping a course that is not enrolled")
    public void testDropNonexistentCourse() {
        assertFalse(student.dropCourse("cs105"));
    }

    @Test
    @DisplayName("Should calculate total credits for enrolled courses")
    public void testGetTotalCredits() {
        student.enrollInCourse(new Course("cs101", "programming", 5));
        student.enrollInCourse(new Course("cs201", "Math", 6));

        assertEquals(11, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should return zero total credits when no courses are enrolled")
    public void testGetTotalCreditsWithNoCourses() {
        assertEquals(0, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should calculate a 4.0 GPA when all grades are A")
    public void testCalculateGpaWithAllAGrades() {
        Map <Course, String> grades = new HashMap<>();
        grades.put(new Course("cs101", "programming", 5), "A");
        grades.put(new Course("math101", "Math", 3), "A");
        student.calculateGpa(grades);
        assertEquals(4, student.getGpa());
    }

    @Test
    @DisplayName("Should calculate a weighted GPA for mixed grades")
    public void testCalculateWeightedGpaWithMixedGrades() {
        Map <Course, String> grades = new HashMap<>();
        grades.put(new Course("cs101", "programming", 5), "A");
        grades.put(new Course("math101", "Math", 4), "B");
        grades.put(new Course("algorithms317", "Algorithms", 6), "C");
        student.calculateGpa(grades);
        assertEquals(44.0 / 15, student.getGpa(), 0.001);

        grades.put(new Course("lo206", "logic", 2), "C");
        student.calculateGpa(grades);
        assertEquals(48.0 / 17.0, student.getGpa(), 0.01);
    }

    @Test
    @DisplayName("Should reject an invalid grade")
    public void testCalculateGpaWithInvalidGrade() {
        Map <Course, String> grades = new HashMap<>();
        grades.put(new Course("Invalid101", "Invalid Course", 2), "X");
        assertThrows(IllegalArgumentException.class,() -> student.calculateGpa(grades));
    }

    @Test
    @DisplayName("Should handle an empty grade map")
    public void testCalculateGpaWithEmptyGradeMap() {
        Map <Course, String> grades = new HashMap<>();
        assertThrows(IllegalArgumentException.class,() -> student.calculateGpa(grades));
    }
    @Test
    @DisplayName("Test the naming Role")
    public void testStudentRole() {
        assertEquals("Student", student.getRole());
    }

}
