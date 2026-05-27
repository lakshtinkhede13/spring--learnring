package study.tracker.studyapi.controller;

import study.tracker.studyapi.entity.studysession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import study.tracker.studyapi.service.studyservice;

import java.util.List;
@RestController
@RequestMapping("/session")
public class studycont {
    @Autowired
    private studyservice studyservice;

    //create krne ke liye post mapping

    @PostMapping
    public studysession studysession(@RequestBody studysession studysession){
        return studyservice.save(studysession);
    }

    //read krne ke liye get
    @GetMapping
    public List<studysession>studysession(){
        return studyservice.getAll();
    }
    //update krne ke liye
    @PutMapping("/{userid}")
    public studysession studysessin(String userid, @PathVariable studysession studysession){
        return studyservice.update(userid,studysession);
    }


}
