package com.example.demo;
import java.util.Scanner;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class car {
    @RequestMapping("/home")
    public String speed() {

        return "Car is going in 100kmph";
    }
        @RequestMapping("/view")
        public String view(){

            return "shows the car is going in 100kmph";
    }




}
