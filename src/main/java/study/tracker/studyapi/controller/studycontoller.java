package study.tracker.studyapi.controller;

import org.apache.catalina.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import study.tracker.studyapi.entity.taskentity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import study.tracker.studyapi.entity.userentity;
import study.tracker.studyapi.repo.userrepo;
import study.tracker.studyapi.service.taskservice;
import study.tracker.studyapi.service.userservice;

import java.security.Principal;
import java.util.List;
@RestController
@RequestMapping("/study")
public class studycontoller {

    @Autowired
    private taskservice taskservice;
    @Autowired
    private userrepo userrepo;

    // crate krne ke liye post
    @PostMapping
    public taskentity  taskentity(@RequestBody taskentity taskentity, Principal principal){
        taskservice.save(taskentity);
        userentity userentity = userrepo.findByUsername(principal.getName());
        userentity.getTaskentity().add(taskentity);
        userrepo.save(userentity);

        return taskentity;


    }
    @GetMapping
    public List<taskentity> taskentit(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String usename = authentication.getName();
         //User user = userservice.findByUsername(usename);


        return taskservice.getAll();
    }
   @PutMapping("/{id}")
    public taskentity taskentity(String id,@PathVariable taskentity taskentity){
        return null;
   }
}
