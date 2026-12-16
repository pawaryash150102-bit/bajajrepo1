package com.yash.clss;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class MyController {
	@GetMapping("/first")
	public String getMethodName() {
		return new String("hello from get HEllo mapping");
	}
	
	@GetMapping("/sec")
	public String getMethodName1() {
		return new String("sec");
	}
	
	
	
	
}
