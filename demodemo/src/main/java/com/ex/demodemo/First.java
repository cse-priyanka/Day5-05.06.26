package com.ex.demodemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class First {
    @GetMapping("/hello")
    public String sayHello(){
        return "Hi";
    }
    @GetMapping("/name")
    public String name(){
        return "PRIYANKA G";
    }
    @GetMapping("/address")
    public String address(){
        return "CheranMaNagar, Coimbatore";
    }
    @GetMapping("/favcolor")
    public String favcolor(){
        return "Blue";
    }
}
