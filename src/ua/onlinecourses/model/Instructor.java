
package ua.onlinecourses.model;

import java.util.Objects;
import ua.onlinecourses.util.InstructorUtils;

public class Instructor {
    private String firstName;
    private String lastName;
    private int expertise;

    public Instructor(String firstName, String lastName, int expertise) {
        setFirstName(firstName);
        setLastName(lastName);
        setExpertise(expertise);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (InstructorUtils.isValidName(firstName)) this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
       if (InstructorUtils.isValidName(lastName)) this.lastName = lastName;
    }

    public int getExpertise() {
        return expertise;
    }

    public void setExpertise(int expertise) {
        if (InstructorUtils.isValidExpertise(expertise)) this.expertise = expertise;
    }
    
    public Instructor createInstructor(String firstName, String lastName, int expertise) {
        if (InstructorUtils.isValidName(firstName) && InstructorUtils.isValidName(lastName) && InstructorUtils.isValidExpertise(expertise) ) {
            return new Instructor(firstName, lastName, expertise);
        }
        return null;
    }

    @Override
    public String toString() {
        return "Instructor{" + "firstName=" + firstName + ", lastName=" + lastName + ", expertise=" + expertise + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + Objects.hashCode(this.firstName);
        hash = 89 * hash + Objects.hashCode(this.lastName);
        hash = 89 * hash + this.expertise;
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
        final Instructor other = (Instructor) obj;
        if (this.expertise != other.expertise) {
            return false;
        }
        if (!Objects.equals(this.firstName, other.firstName)) {
            return false;
        }
        return Objects.equals(this.lastName, other.lastName);
    }
    
    
    
    
}
