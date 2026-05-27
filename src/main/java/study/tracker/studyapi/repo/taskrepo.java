package study.tracker.studyapi.repo;

import study.tracker.studyapi.entity.taskentity;
import org.springframework.data.mongodb.repository.MongoRepository;



public interface taskrepo extends MongoRepository<taskentity , String> {
    taskentity findByUsername(String username);
}
