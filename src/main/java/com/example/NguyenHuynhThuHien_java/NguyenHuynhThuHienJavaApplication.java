package com.example.NguyenHuynhThuHien_java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController 
public class NguyenHuynhThuHienJavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(NguyenHuynhThuHienJavaApplication.class, args);
	}
 @RequestMapping(value="/")
    public String hello () {
        return "Hello Spring Boot!";
    }
}
