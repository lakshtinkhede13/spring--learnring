package study.tracker.studyapi.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "study")
public class taskentity {
   @Id
    private String id;
 private String username;
    private String title;
    private String dec;
    private Boolean completed;
    private String priority;
    private LocalDateTime createdAt;






}
