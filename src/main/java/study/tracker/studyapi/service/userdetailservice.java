package study.tracker.studyapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import study.tracker.studyapi.entity.userentity;
import study.tracker.studyapi.repo.userrepo;

@Service
public class userdetailservice  implements UserDetailsService{
    @Autowired
    private userrepo userrepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        userentity user = userrepo.findByUsername(username);
        if (user != null){
            UserDetails userdetail = User.builder().username(user.getUsername())
                    .password(user.getPassword())
                    .roles(user.getRoles().toArray(new String[0])) //user.getroles yaha list liye humlog 2 then uskoo arra
                    // y me convert kiya
                    // fir datatype me convert krna tha usme de diye
                    .build();
            return userdetail;
            // ye tab call hoga jab user mil jayega tab nhi milega to thow kr dege exception
        }
        throw new UsernameNotFoundException("username not found " + username);

    }
}
