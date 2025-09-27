
package ua.onlinecourses.model;
import java.time.LocalDate;
import java.util.Objects;
import ua.onlinecourses.util.CourseUtils;

public class Course {
    
    private String title;
    private String description;
    private int credits;
    private LocalDate startDate;
    
     public Course(String title, String description, int credits, LocalDate startDate) {
        setTitle(title);
        setDescription(description);
        setCredits(credits);
        setStartDate(startDate);
    }

    public Course() {
    }
    
    public Course createCourse(String title, String description, int credits, LocalDate startDate) {
        if (CourseUtils.isValidTitle(title) && CourseUtils.isValidDescription(description) && CourseUtils.isValidCredit(credits) && CourseUtils.isValidstartDate(startDate) ) {
            return new Course(title, description, credits, startDate);
        }
        return null;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (CourseUtils.isValidDescription(description)) {
            this.description = description;
        }
        
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (CourseUtils.isValidCredit(credits)) this.credits = credits;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        if (CourseUtils.isValidstartDate(startDate)) this.startDate = startDate;
    }

    public String getTitle(){
        return title;
    }
    
    public void setTitle(String title){
        if (CourseUtils.isValidTitle(title)) this.title=title;
    }

    @Override
    public String toString() {
        return "Course{" + "title=" + title + ", description=" + description + ", credits=" + credits + ", startDate=" + startDate + '}';
    }
    
    

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.title);
        hash = 29 * hash + Objects.hashCode(this.description);
        hash = 29 * hash + this.credits;
        hash = 29 * hash + Objects.hashCode(this.startDate);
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
        final Course other = (Course) obj;
        if (this.credits != other.credits) {
            return false;
        }
        if (!Objects.equals(this.title, other.title)) {
            return false;
        }
        if (!Objects.equals(this.description, other.description)) {
            return false;
        }
        return Objects.equals(this.startDate, other.startDate);
    }

   
    
    
    
    
}
