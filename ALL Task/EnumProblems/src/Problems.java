import java.util.ArrayList;

public class Problems {
    private String name;
    private String description;
    private String type;
    private boolean isSolved = false;

    public Problems(String name,String description,ProblemType type){
        this.name = name;
        this.description = description;
       this.isSolved = false;
    }

    public String getName(){
        return name;
    }

    public String setName(String newName){
        return newName;
    }



    public boolean isSolved() {
        return isSolved = true;
    }
}
