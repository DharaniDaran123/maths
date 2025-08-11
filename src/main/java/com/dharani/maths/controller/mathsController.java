package com.dharani.maths.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dharani.maths.service.mathsService;

@RestController
@RequestMapping("/api")
public class mathsController {

	private mathsService service;

	mathsController(mathsService service){this.service=service;}
	@GetMapping("/add/{a}/{b}")
	public String add(@PathVariable int a,@PathVariable int b) 
	{
		int result= service.add(a,b);
		return "Output is :"+result;
	}
}
