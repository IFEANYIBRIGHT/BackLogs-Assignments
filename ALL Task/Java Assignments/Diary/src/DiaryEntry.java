import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DiaryEntry {
    private String id;
    private String title;
    private String body;
    private LocalDateTime dateCreated;

   DiaryEntry(String id,String title,String body){
        this.id = id;
        this.title = title;
        this.body = body;
        this.dateCreated = LocalDateTime.now();
     }

    public String date(){
         DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
        return dateCreated.format(formatter);

    }
     public String getId(){return id;}

    public String getTitle(){return title;}

    public String getBody(){return body;}

    public String setTitle(String newTitle){return  newTitle;}

    public String setBody(String newBody){return newBody;}



}
