package springaop.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import springaop.service.CustomUserDetailsService;

@RestController // SpringContainer wil have this instance
public class GreetingController {

    private CustomUserDetailsService customUserDetailsService;

    @GetMapping("/")
    public String getGreeting(){
        return "Happy new year";
    }

    @GetMapping("signup")
    public void saveUser(@PathVariable String name, @PathVariable String password){
        customUserDetailsService.insertUser(name, password);
    }

    // exclude some methods

}
