class Student {
    int id;
    String name;
    String program;

    public Student(int id, String name, String program) {
        this.id = id;
        this.name = name;
        this.program = program;
    }

    public void displayStudentDetails() {
        System.out.println("Student ID: " + id + ", Name: " + name + ", Program: " + program);
    }
}

class Instructor {
    int id;
    String name;
    String department;
    String title;

    public Instructor(int id, String name, String department, String title) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.title = title;
    }

    public void displayInstructorDetails() {
        System.out.println("Instructor ID: " + id + ", Name: " + name + ", Dept: " + department + ", Title: " + title);
    }
}

class Course {
    int id;
    String syllabus;
    String title;
    String credits;
    String prerequisite;

    public Course(int id, String syllabus, String title, String credits, String prerequisite) {
        this.id = id;
        this.syllabus = syllabus;
        this.title = title;
        this.credits = credits;
        this.prerequisite = prerequisite;
    }

    public void displayCourseDetails() {
        System.out.println("Course ID: " + id + ", Title: " + title + ", Credits: " + credits);
    }
}

class CourseOffering {
    int studentId;
    int instructorId;
    int courseId;
    String time;
    int sectionNo;
    int roomId;
    int year;
    char semester;

    public CourseOffering(int studentId, int instructorId, int courseId, String time, int sectionNo, int roomId, int year, char semester) {
        this.studentId = studentId;
        this.instructorId = instructorId;
        this.courseId = courseId;
        this.time = time;
        this.sectionNo = sectionNo;
        this.roomId = roomId;
        this.year = year;
        this.semester = semester;
    }

    public void displayOfferingDetails() {
        System.out.println("Offering Course ID: " + courseId + " for Student ID: " + studentId + " with Instructor ID: " + instructorId + " (Section: " + sectionNo + ")");
    }
}

public class PracticeProblem07 {
    public static void main(String[] args) {
        Student s = new Student(1001, "Alice", "Computer Science");
        Instructor i = new Instructor(501, "Dr. Smith", "Computer Science", "Professor");
        Course c = new Course(201, "Object Oriented Programming Syllabus", "Java OOP", "3", "Basic Programming");
        CourseOffering co = new CourseOffering(1001, 501, 201, "10:00 AM", 2, 404, 2026, 'F');

        s.displayStudentDetails();
        i.displayInstructorDetails();
        c.displayCourseDetails();
        co.displayOfferingDetails();
    }
}