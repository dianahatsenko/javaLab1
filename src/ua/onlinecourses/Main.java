package ua.onlinecourses;

import ua.onlinecourses.model.*;
import java.time.LocalDate;




public class Main {
 
    
    public static void main(String[] args) {
        myModule Topic1= new myModule("Mathematic", "Mathematic for students");
        Assignment Math = new Assignment(Topic1, LocalDate.parse("2025-11-20"), 100, Mark.GOOD);
        switch(Math.mark()){
            case LOW:
                System.out.println("Your mark is 2.");
                break;
            case GOOD:
                System.out.println("Your mark is 4.");
                break;
            case SATISFACTORY:
                System.out.println("Your mark is 3.");
                break;
            case PASSED:
                System.out.println("You passed the exam.");
                break;
            case EXCELLENT:
                System.out.println("Your mark is 5.");
                break;
            case NOT_PASSED:
                System.out.println("You did not pass.");
                break;
            
        }

        String NoteMark = Math.getMark();
        System.out.println(NoteMark);
}
}