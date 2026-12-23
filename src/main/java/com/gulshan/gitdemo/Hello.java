package com.gulshan.gitdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

	@GetMapping("/hi")
	public String sayHi() {
		String name = "Gulshan";
		return "Hi" + name;
	}
}
