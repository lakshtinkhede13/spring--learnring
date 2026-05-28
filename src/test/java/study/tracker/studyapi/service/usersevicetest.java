package study.tracker.studyapi.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import study.tracker.studyapi.entity.userentity;
import study.tracker.studyapi.repo.userrepo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class usersevicetest {

    @Autowired
    private userrepo userrepo;


   @Test
    public void testFindByUsername(){


       //assertEquals(, userrepo.findByUsername("ram"));
       assertNotNull( userrepo.findByUsername("laksh"));
       

    }
}
