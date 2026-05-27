package study.tracker.studyapi.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import study.tracker.studyapi.entity.taskentity;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import study.tracker.studyapi.repo.taskrepo;

import java.util.List;

@Data
@Service
public class taskservice {
    @Autowired
    private taskrepo taskrepo;

    //create krna h

    public taskentity save(taskentity taskentity){
        return taskrepo.save(taskentity);
    }

    // read krne ke liye

    public List<taskentity>getAll(){
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String username = auth.getName();
        return  taskrepo.findAll();
    }

    //update krne ke liye
    public taskentity taskentity(String id , taskentity taskentity){
        taskentity get = taskrepo.findById(id).orElse(null);
        get.setId(taskentity.getId());
        get.setDec(taskentity.getDec());
        get.setCompleted(taskentity.getCompleted());
        get.setTitle(taskentity.getTitle());
        get.setPriority(taskentity.getPriority());
        return taskrepo.save(get);
    }
    public void findByUsername(String usename){

    }

}
