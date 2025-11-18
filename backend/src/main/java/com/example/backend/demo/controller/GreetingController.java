package com.example.backend.demo.controller;

import com.example.backend.demo.entity.User;
import com.example.backend.demo.service.MyAbstract;
import com.example.backend.demo.service.MyInterface;
import com.example.backend.demo.service.RandomService;
import com.example.backend.demo.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
//import org.apache.logging.log4j.Logger;
//import org.apache.logging.log4j.LogManager;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@RestController
@CrossOrigin
public class GreetingController extends MyAbstract implements MyInterface {

    //private static final Logger log = LogManager.getLogger(GreetingController.class);
    private static final Logger log = LoggerFactory.getLogger(GreetingController.class);

    @Autowired
    private RandomService randomService;

    @Autowired
    private UserService userService;

    private int counter = 0;

    @GetMapping("/greeting")
    public ResponseEntity<String> greeting() {
        this.randomService.getRandom();
        incrementCounter();
        testGreeting();
        myMethod();
        return ResponseEntity.ok().body("User");
    }

    private void incrementCounter() {
        counter++;
        System.out.println("REQUEST " + counter);
    }

    private void testGreeting() {
        log.info("REQUEST TEST {}", counter);
        System.currentTimeMillis();
    }

    @GetMapping(value="/change", produces="application/json")
    public ResponseEntity<String> change(@RequestParam(name = "currentName") String currentName) {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        HttpServletResponse response = requestAttributes.getResponse();
        String traceParent = request.getHeader("traceparent");
        System.out.println("############### " + traceParent + " ###############");

        randomService.getRandom();
        int call = this.randomService.getVeryBigData("localhost:1234");

        String names = userService.getUserNames();
        System.out.println("FOUND USERS: " + names);

        if (currentName.equals("User")) return ResponseEntity.ok().body("World");
        else return ResponseEntity.ok().body("User");
    }

    @GetMapping(value = "/exception")
    public ResponseEntity<String> throwException() {
        throw new RuntimeException("EXCEPTION ON PURPOSE");
    }

    @Override
    public void myMethod() {
        System.out.println("MY METHOD");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
