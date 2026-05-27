package study.tracker.studyapi.entity;

import lombok.Data;
import lombok.NonNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "session")
public class studysession {
    @Id
    //@NonNull
    private String userid;
    private String subject;
    private LocalDateTime starttime;
    private LocalDateTime endpoint;
    @DBRef
    private userentity user;
    public void setStarttime(LocalDateTime starttime) {
        this.starttime = starttime;
    }

    public String getUserid() {
        return userid;
    }

    public userentity getUser() {
        return user;
    }

    public LocalDateTime getStarttime() {
        return starttime;
    }

    public LocalDateTime getEndpoint() {
        return endpoint;
    }

    public String getSubject() {
        return subject;
    }


}
