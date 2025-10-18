
package ua.onlinecourses.model;

import java.util.Objects;
import ua.onlinecourses.util.ModuleUtils;

public record myModule(String title, String content){
   
    public myModule(String title, String content) {
        if(ModuleUtils.isValidTitle(title) && ModuleUtils.isValidContent(content)) {
        this.title = title;
        this.content = content;
        } else {
            throw new IllegalArgumentException("Invalid parameters");
        } 
    }
    
 
     public myModule createModule(String title, String Contnent) {
        if (ModuleUtils.isValidTitle(title) &&
                ModuleUtils.isValidContent(content)) {
            return new myModule(title, content);
        }
        return null;
    }
     
    
}
