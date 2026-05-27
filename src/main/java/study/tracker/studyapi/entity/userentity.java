package study.tracker.studyapi.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@Document(collection = "usermodule")
public class userentity {
    @Id
    private String id;
    private String username;
    private String password;
    @DBRef
    private List<taskentity> taskentity = new ArrayList<>();
    @DBRef
    private List<studysession> studysession;

    private List<String> roles;
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public List<String> getRoles() {
        return roles;
    }
}