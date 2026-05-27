package study.tracker.studyapi.controller;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import study.tracker.studyapi.config.jwtutil;
import study.tracker.studyapi.entity.userentity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import study.tracker.studyapi.service.userservice;

import java.util.List;
@RestController
@RequestMapping("/usermodule")
public class usercontoller {
@Autowired
    private userservice userservice;
@Autowired
private jwtutil jwtutil;
@Autowired
private AuthenticationManager authenticationManager;
@PostMapping
    public userentity userentity(@RequestBody userentity userentity){

     userservice.savenewuser(userentity);
     return userentity;

}

@GetMapping
    public List<userentity>userentities(){
    return  userservice.getAll();
}

    @PostMapping("/public/login")
    public String login(@RequestBody userentity userentity) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userentity.getUsername(),
                        userentity.getPassword()
                )
        );
        return jwtutil.generateToken(userentity.getUsername());
    }


}