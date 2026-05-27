package study.tracker.studyapi.repo;

import study.tracker.studyapi.entity.studysession;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface studyrepo extends MongoRepository<studysession,String> {

}
