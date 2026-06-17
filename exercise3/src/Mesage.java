import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Mesage {
    private String sender;
    private String content;
    private LocalDateTime timestamp;

    public Mesage(String sender, String content){
        this.sender = sender;
        this.content = content;
        this.timestamp = LocalDateTime.now();
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getFormatedTimestamp(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return timestamp.format(formatter);
    }

    @Override
    public String toString(){
        return String.format("[%s] %s: %s", getFormatedTimestamp(), sender, content);
    }
}
