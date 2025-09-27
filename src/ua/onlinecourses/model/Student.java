
package ua.onlinecourses.model;

import java.time.LocalDate;
import java.util.Objects;
import ua.onlinecourses.util.StudentUtils;


public class Student {
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate enrollmentDate;
    
    public Student(String firstName, String lastName, String email, LocalDate enrollmentDate) {
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
        setEnrollmentDate(enrollmentDate);
    }
  
    public Student() {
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
    
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
       if (StudentUtils.isValidName(firstName)) this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (StudentUtils.isValidName(lastName)) this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
       if (StudentUtils.isValidEmail(email)) this.email = email;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        if (StudentUtils.isValidEnrollmentDate(enrollmentDate)) this.enrollmentDate = enrollmentDate;
    }

    @Override
    public String toString() {
        return "Student{" + "firstName=" + firstName + ", lastName=" + lastName + ", email=" + email + ", enrollmentDate=" + enrollmentDate + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 97 * hash + Objects.hashCode(this.firstName);
        hash = 97 * hash + Objects.hashCode(this.lastName);
        hash = 97 * hash + Objects.hashCode(this.email);
        hash = 97 * hash + Objects.hashCode(this.enrollmentDate);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Student other = (Student) obj;
        if (!Objects.equals(this.firstName, other.firstName)) {
            return false;
        }
        if (!Objects.equals(this.lastName, other.lastName)) {
            return false;
        }
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        return Objects.equals(this.enrollmentDate, other.enrollmentDate);
    }
    
    

    
    
}
