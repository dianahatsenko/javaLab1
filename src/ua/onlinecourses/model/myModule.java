
package ua.onlinecourses.model;

import java.util.Objects;
import ua.onlinecourses.util.ModuleUtils;

public class Module{
    private String title;
    private String content;

    public Module(String title, String content) {
        setTitle(title);
        setContent(content);
    }
    
    public String getTitle(){
        return title;
    }
    
    public void setTitle(String title){
        if(ModuleUtils.isValidTitle(title)){
            this.title = title;
        }
      
}
     public String getContent(){
        return content;
    }
    public void setContent(String content){
        if(ModuleUtils.isValidContent(content)){
            this.content = content;
        }
    }
     public Module createModule(String title, String Contnent) {
        if (ModuleUtils.isValidTitle(title) &&
                ModuleUtils.isValidContent(content)) {
            return new Module(title, content);
        }
        return null;
    }

    @Override
    public String toString() {
        return "Module{" + "title=" + title + ", content=" + content + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 41 * hash + Objects.hashCode(this.title);
        hash = 41 * hash + Objects.hashCode(this.content);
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
        final Module other = (Module) obj;
        if (!Objects.equals(this.title, other.title)) {
            return false;
        }
        return Objects.equals(this.content, other.content);
    }
     
    
}
