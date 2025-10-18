
package ua.onlinecourses.model;
import java.time.LocalDate;
import java.util.Objects;
import ua.onlinecourses.util.CourseUtils;

public record Course(String title, String description, int credits, LocalDate startDate) {
    
   
    
     public Course(String title, String description, int credits, LocalDate startDate) {
        if (CourseUtils.isValidDescription(description) && CourseUtils.isValidCredit(credits) && CourseUtils.isValidstartDate(startDate) && CourseUtils.isValidTitle(title)) {
        this.title = title;
        this.description=description;
        this.credits=credits;
        this.startDate=startDate;
        } else {
            throw new IllegalArgumentException("Invalid parameters");
        }
    }

    
    public Course createCourse(String title, String description, int credits, LocalDate startDate) {
        if (CourseUtils.isValidTitle(title) && CourseUtils.isValidDescription(description) && CourseUtils.isValidCredit(credits) && CourseUtils.isValidstartDate(startDate) ) {
            return new Course(title, description, credits, startDate);
        }
        return null;
    }

  
}
