package com.example.helloworld.controller;

//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @RequestMapping(value = "/tltl",method = RequestMethod.GET)//等价于@GetMapping
    public String hello(String nickname,String phone){
        System.out.println(phone);
        return "hi"+nickname;
    }
}
