package ua.onlinecourses;

import ua.onlinecourses.util.StudentUtils;
import ua.onlinecourses.util.InstructorUtils;
import java.time.LocalDate;
import ua.onlinecourses.model.Assignment;
import ua.onlinecourses.model.Course;
import ua.onlinecourses.model.Instructor;
import ua.onlinecourses.model.Module;
import ua.onlinecourses.model.Student;

public class Main {
    public static void main(String[] args) {
   
        Student student1 = new Student("Diana", "Hatsenko", "diana.hatsenko@university.edu", LocalDate.now());
        Student student2 = new Student().createStudent("Artem", "Fivko",
                "artem.fivko@university.edu", LocalDate.now().minusMonths(6));

        Instructor instructor1 = new Instructor("Sasha", "Kyshnir", 10);
        Instructor instructor2 = instructor1.createInstructor("Alina", "Skrypa", 20);

        Course course1 = new Course("History", "Ukrainion history", 3, LocalDate.now().plusDays(10));
        Course course2 = course1.createCourse("Mathematics", "Algebra and geometry", 4, LocalDate.now());

        Module module1 = new Module("OOP", "Base of oop");
        Module module2 = module1.createModule("Collections", "Lists, Maps, Sets");

        Assignment assignment1 = new Assignment(module1, LocalDate.now().plusDays(7), 80);
        Assignment assignment2 = assignment1.createAssignment(module2, LocalDate.now().plusMonths(1), 110); // має провалитися

        System.out.println(student1);
        System.out.println(student2);
        System.out.println(instructor1);
        System.out.println(instructor2);
        System.out.println(course1);
        System.out.println(course2);
        System.out.println(module1);
        System.out.println(module2);
        System.out.println(assignment1);
        System.out.println("assignment2 (невдала валідація): " + assignment2);


        String formattedName = StudentUtils.formatName(student1.getFirstName(), student1.getLastName());
        String formattedEmail = StudentUtils.formatEmail("   DIANA.HATSENKO@university.edu  ");
        String generatedEmail = StudentUtils.generateEmailFromNames("Artem", "Fivko");

        System.out.println("Formatted name: " + formattedName);
        System.out.println("Formatted email: " + formattedEmail);
        System.out.println("Generated email: " + generatedEmail);

        String instructorFullName = InstructorUtils.formatName(instructor1.getFirstName(), instructor1.getLastName());
        System.out.println("Instructor full name: " + instructorFullName);


        Student invalidStudent = new Student();
        invalidStudent.setEmail("email"); 
        invalidStudent.setFirstName("");     
        System.out.println("Invalid student: " + invalidStudent);

        Assignment invalidAssignment = new Assignment();
        invalidAssignment.setMaxPoints(200); // не пройде валідацію
        System.out.println("Invalid assignment: " + invalidAssignment);

    }
}
