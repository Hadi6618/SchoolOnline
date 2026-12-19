package com.bootcamp.onlineschool.model;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher Class Tests")
class TeacherTest {

    private Teacher teacher;

    @BeforeEach
    void setUp() {
        teacher = new Teacher("TCH001", "Alex Smith", "alex@school.edu", "Computer Science");
    }

    @Test
    @DisplayName("Should create a teacher with inherited user information")
    void testTeacherCreation() {
        assertNotNull(teacher);
        assertEquals(teacher, new Teacher("TCH001", "Alex Smith", "alex@school.edu", "Computer Science"));
        assertEquals("TCH001", teacher.getId());
        assertEquals("Alex Smith", teacher.getName());
        assertEquals("alex@school.edu", teacher.getEmail());
    }

    @Test
    @DisplayName("Should expose the teacher department and role")
    void testDepartmentAndRole() {
        assertEquals("Computer Science", teacher.getDepartment());
        assertEquals("Teacher", teacher.getRole());
    }

    @Test
    @DisplayName("Should assign a course")
    void testAssignCourse() {
        Course course1 = new Course("cs101", "programming", 5);
        Course course2 = new Course("cs102", "math", 3);

        teacher.assignCourse(course1);
        teacher.assignCourse(course2);

        assertEquals(2, teacher.getCoursesTaught().size());
        assertEquals(List.of(course1, course2), teacher.getCoursesTaught());

        assertThrows(IllegalArgumentException.class, () -> teacher.assignCourse(new Course("cs102", "different", 2)));
        assertThrows(IllegalArgumentException.class, () -> teacher.assignCourse(null));
    }


    @Test
    @DisplayName("Should remove an assigned course")
    void testRemoveCourse() {
        Course course = new Course("cs101", "Programming", 5);
        teacher.assignCourse(course);

        assertTrue(teacher.removeCourse("cs101"));
        assertTrue(teacher.getCoursesTaught().isEmpty());
        assertFalse(teacher.removeCourse("cs101"));
    }

    @Test
    @DisplayName("Should dispatch roles through User references")
    void testUserPolymorphism() {
        User teacherUser = teacher;
        User studentUser = new Student("STU001", "Sam Lee", "sam@school.edu");

        assertEquals("Teacher", teacherUser.getRole());
        assertEquals("Student", studentUser.getRole());
    }
}
