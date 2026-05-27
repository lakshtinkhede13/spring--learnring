package study.tracker.studyapi.repo;

import org.apache.catalina.User;
import study.tracker.studyapi.entity.userentity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface  userrepo extends MongoRepository<userentity,String> {
    userentity findByUsername(String username);
}
