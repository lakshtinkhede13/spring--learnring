package study.tracker.studyapi.service;


import study.tracker.studyapi.entity.studysession;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import study.tracker.studyapi.repo.studyrepo;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class studyservice {
    @Autowired
    private studyrepo studyrepo;


    //create
    public studysession save(studysession studysession){
        studysession.setStarttime(LocalDateTime.now());
    return studyrepo.save(studysession);
    }

    //read
    public List<studysession> getAll(){
        return studyrepo.findAll();
    }
    //update
    public studysession update(String userid , studysession studysession){
        studysession task = studyrepo.findById(userid).orElse(null);
         task.setUserid(studysession.getUserid());
         task.setUser(studysession.getUser());
         task.setStarttime(studysession.getStarttime());
         task.setEndpoint(studysession.getEndpoint());
         task.setSubject(studysession.getSubject());
         return studyrepo.save(task);
    }
}
