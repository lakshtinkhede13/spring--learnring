package study.tracker.studyapi.service;

import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import study.tracker.studyapi.repo.userrepo;

public class userdetailservicetest {


    @Autowired
    private userdetailservice userdetailsercive;

    @Mock
    private userrepo userrepo;


    void loadUserByUsernameTest(){

        UserDetails user = userdetailsercive.loadUserByUsername("ram");
    }
}
