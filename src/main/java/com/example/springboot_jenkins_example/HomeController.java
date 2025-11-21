package com.example.springboot_jenkins_example;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@RequestMapping("/test")
	public String test() {
		return " this is freestyle maven test";  //freestyle to maven 
	}
}
