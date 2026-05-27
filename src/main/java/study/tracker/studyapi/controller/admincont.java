package study.tracker.studyapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import study.tracker.studyapi.entity.userentity;
import study.tracker.studyapi.service.userservice;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class admincont {
    @Autowired
    private userservice userservice;

   @GetMapping("/all-users")
    public ResponseEntity<List> getalluser(){
        List<userentity> all = userservice.getAll();
        if (all != null && ! all.isEmpty()){
            return new ResponseEntity<>(all, HttpStatus.OK);
        }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/create-admin-user")
    public void createadmin(@RequestBody userentity userentity){
       userservice.savveadmin(userentity);
    }
}
