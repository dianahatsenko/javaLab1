
package ua.onlinecourses.model;

import java.time.LocalDate;
import java.util.Objects;
import ua.onlinecourses.util.StudentUtils;


public record Student(String firstName, String lastName, String email, LocalDate enrollmentDate) {
    
    public Student(String firstName, String lastName, String email, LocalDate enrollmentDate) {
        if (StudentUtils.isValidName(firstName) && StudentUtils.isValidName(lastName) && StudentUtils.isValidEmail(email) && StudentUtils.isValidEnrollmentDate(enrollmentDate)) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.enrollmentDate = enrollmentDate;
        } else {
            throw new IllegalArgumentException("Invalid parameters");
        } 
    }
  

    public Student createStudent(String firstName, String lastName, String email, LocalDate enrollmentDate) {
        if (StudentUtils.isValidName(firstName) &&
                StudentUtils.isValidName(lastName) &&
                StudentUtils.isValidEmail(email) &&
                StudentUtils.isValidEnrollmentDate(enrollmentDate)) {
            return new Student(firstName,  lastName,  email,  enrollmentDate);
        }
        return null;
    }
    
   
}
