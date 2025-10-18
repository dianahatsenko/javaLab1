
package ua.onlinecourses.model;

import java.util.Objects;
import ua.onlinecourses.util.InstructorUtils;

public record Instructor(String firstName, String lastName, int expertise) {

    public Instructor(String firstName, String lastName, int expertise) {
        if (InstructorUtils.isValidName(firstName) && InstructorUtils.isValidName(lastName) && InstructorUtils.isValidExpertise(expertise)) {
        this.firstName=firstName;
        this.lastName=lastName;
        this.expertise=expertise;  
        } else {
            throw new IllegalArgumentException("Invalid parameters");
        }
        
    }

    
    public Instructor createInstructor(String firstName, String lastName, int expertise) {
        if (InstructorUtils.isValidName(firstName) && InstructorUtils.isValidName(lastName) && InstructorUtils.isValidExpertise(expertise) ) {
            return new Instructor(firstName, lastName, expertise);
        }
        return null;
    }

  
}
