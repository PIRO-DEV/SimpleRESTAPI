package dev.piro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@SpringBootApplication
public class SimpleRestAPIApplication {
    public static void main(String[] args) {
        SpringApplication.run(SimpleRestAPIApplication.class, args);
    }
}

@RestController
class Controller {

    @GetMapping("/hello")
    ResponseEntity<String> hello() {
        return ResponseEntity.ok().body("Hello!");
    }
}