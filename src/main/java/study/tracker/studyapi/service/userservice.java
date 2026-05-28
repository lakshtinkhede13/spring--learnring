package study.tracker.studyapi.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import study.tracker.studyapi.entity.userentity;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import study.tracker.studyapi.repo.userrepo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Data
@Service
public class userservice {
    @Autowired
    private userrepo userrepo;
    @Autowired
    private final PasswordEncoder passwordEncoder;//instance obj created by class is know as
    public void savenewuser(userentity userentity){

        userentity.setPassword(passwordEncoder.encode(userentity.getPassword()));
        userentity.setRoles(Arrays.asList("user"));
        userrepo.save(userentity);
    }

    public void savveadmin(userentity userentity){

        userentity.setPassword(passwordEncoder.encode(userentity.getPassword()));
        userentity.setRoles(Arrays.asList("admin" , "adin"));
        userrepo.save(userentity);
    }

    public userentity savee(userentity userentity){
        return userrepo.save(userentity);
    }

    // read krne ke liye

    public List<userentity> getAll(){
        return  userrepo.findAll();
    }




    }


