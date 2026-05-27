package study.tracker.studyapi.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import study.tracker.studyapi.service.userdetailservice;


@Configuration
@EnableWebSecurity // spring secrity on karo iske bina rule appl nhi hoge
public class springsecurity extends WebSecurityConfigurerAdapter { // defalut rule nhi chaiye aplnne hisab se likhunga

    @Autowired // obj banta
    private userdetailservice userdetailservice;

    @Override
    protected void configure(HttpSecurity http) throws Exception { // yaha secr rules likhte ha
        http.authorizeRequests()
                .antMatchers("/admin/**").hasRole("admin")
                .anyRequest().permitAll()

                ///request URHO RULW STA.anyRequest().permitAll()
                .and()

                .httpBasic(); // basic autho ko unable kr do
        http.csrf().disable();
        http.sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS); //sever session save nhi krega


    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userdetailservice).passwordEncoder(passwordEncoder()); //password ko hash me krga jab plain text me dega
    }// userdetail se user layega fir uska password hash me convert krrga
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
        //save krne ke liye use kiya password ko random kr dega
    }
    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean(); // login verify
    }
}
