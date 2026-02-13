package com.example.my_api_testing;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    // Testing GET Request
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello! Your Java Spring Boot API is running successfully! ☕";
    }

    // Testing POST Request
    @PostMapping("/test")
    public Map<String, Object> testPost(@RequestBody Map<String, Object> data) {
        // We create a response map to return to Postman
        Map<String, Object> response = new HashMap<>();
        
        response.put("status", "Success");
        response.put("message", "Data received by the Java server!");
        response.put("yourData", data); // This sends back the data you sent in Postman
        
        return response;
    }
}