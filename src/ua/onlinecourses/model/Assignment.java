
package ua.onlinecourses.model;

import java.time.LocalDate;
import java.util.Objects;
import ua.onlinecourses.util.AssignmentUtils;

public class Assignment{
    private Module module;
    private LocalDate dueDate;
    private int maxPoints;

    public Assignment(Module module, LocalDate dueDate, int maxPoints) {
        setModule(module);
        setDueDate(dueDate);
        setMaxPoints(maxPoints);
    }

    public Assignment() {
    }
    
    public Assignment createAssignment(Module module, LocalDate dueDate, int maxPoints) {
        if (AssignmentUtils.isValidDueDate(dueDate) && AssignmentUtils.isValidMaxPoints(maxPoints)) {
            return new Assignment(module, dueDate, maxPoints);
        }
        return null;
    }
    
    
    


    public int getMaxPoints() {
        return maxPoints;
    }

    public void setMaxPoints(int maxPoints) {
        if (AssignmentUtils.isValidMaxPoints(maxPoints)) this.maxPoints = maxPoints;
    }  

    public Module getModule() {
        return module;
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
       if (AssignmentUtils.isValidDueDate(dueDate)) this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "Assignment{" + "module=" + module + ", dueDate=" + dueDate + ", maxPoints=" + maxPoints + '}';
    }
    
    

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 61 * hash + Objects.hashCode(this.module);
        hash = 61 * hash + Objects.hashCode(this.dueDate);
        hash = 61 * hash + this.maxPoints;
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
        final Assignment other = (Assignment) obj;
        if (this.maxPoints != other.maxPoints) {
            return false;
        }
        if (!Objects.equals(this.module, other.module)) {
            return false;
        }
        return Objects.equals(this.dueDate, other.dueDate);
    }
    
    

    
    
}
