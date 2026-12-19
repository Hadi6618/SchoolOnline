# Teacher Test Skeleton Design

## Goal

Provide a JUnit 5 outline in `TeacherTest.java` that gives the learner a checklist
for testing Exercise 7 without supplying test logic or assertions.

## Design

Follow the existing JUnit style in `StudentTest.java`: use the model package,
JUnit 5 `@BeforeEach` and `@Test`, descriptive `@DisplayName` annotations, and
one `Teacher` fixture initialized before each test.

The empty test methods should name these behaviors:

- Teacher construction and inherited ID, name, and email
- Department and role
- Assigning a course, ignoring null/duplicates, and removing a course
- Polymorphic `getRole()` dispatch through `User` references

Keep the methods empty so the learner can write the setup/assertions. Do not edit
production classes or other tests as part of this task.

## Verification

Compile and run the focused `TeacherTest` after adding the skeleton. Since the
test methods contain no assertions, the check verifies JUnit structure and
compilation only; it does not claim that Exercise 7 behavior is correct.
