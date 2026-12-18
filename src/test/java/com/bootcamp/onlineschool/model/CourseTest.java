package com.bootcamp.onlineschool.model;

import java.awt.DisplayMode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Course Class Tests")
public class CourseTest {
    
    private Course course;
    
    @BeforeEach
    public void setUp() {
        course = new Course("cs101", "Programming 1", 5);
    }

    @Test
    @DisplayName("Should create course with valid data")
    public void testCourseCreation() {
        assertNotNull(course);
        assertEquals("cs101", course.getCourseId());
        assertEquals( "Programming 1", course.getName());
        assertEquals(5, course.getCredits());
    }

    @Test
    @DisplayName("Should not allowed create courses with negative or zero credits")
    public void testCoursesNonZeroCredits() {
        assertThrows(IllegalArgumentException.class, () -> new Course("inv001", "Invalid", 0));
        assertThrows(IllegalArgumentException.class, () -> new Course("neg000", "Negative", -5));
    }

    @Test
    @DisplayName("Should update course fields through setters")
    public void testSettersAndGetters() {
        course.setCourseId("math201");
        course.setName("Discrete Mathematics");
        course.setCredits(4);

        assertThrows(IllegalArgumentException.class, () -> course.setCredits(0));
        assertThrows(IllegalArgumentException.class, () -> course.setCredits(-3));

        assertEquals("math201", course.getCourseId());
        assertEquals("Discrete Mathematics", course.getName());
        assertEquals(4, course.getCredits());
    }

    @Test
    @DisplayName("Should format course details with toString")
    public void testToString() {
        assertEquals("Course{id='cs101', name='Programming 1', credits='5'}",
                course.toString());
    }

    @Test
    @DisplayName("Courses with the same ID should be equal and have the same hash code")
    public void testEqualsAndHashCodeForSameCourseId() {
        Course sameCourse = new Course("cs101", "Different title", 3);

        assertEquals(course, sameCourse);
        assertEquals(course.hashCode(), sameCourse.hashCode());
    }

    @Test
    @DisplayName("Courses with different IDs should not be equal")
    public void testNotEqualForDifferentCourseId() {
        Course differentCourse = new Course("math201", "Programming 1", 5);

        assertNotEquals(course, differentCourse);
    }

    @Test
    @DisplayName("Should compare safely with null and objects of other types")
    public void testEqualsWithNullAndDifferentType() {
        assertNotEquals(null, course);
        assertNotEquals("cs101", course);
    }
}