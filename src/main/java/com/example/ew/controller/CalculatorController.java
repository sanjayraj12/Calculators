package com.example.ew.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ew.entity.Entity;
import com.example.ew.service.CalculatorService;

@RestController
@RequestMapping("/calc")
public class CalculatorController {
	
	@Autowired
	 CalculatorService Calculatorservice;
	
	@GetMapping("/add")
	public ResponseEntity<Integer>addnumber(@RequestBody Entity req)
	{
		return new ResponseEntity<>(Calculatorservice.add(req.getA(),req.getB()),HttpStatus.ACCEPTED);
		
	}
	
	@GetMapping("/sub")
	public ResponseEntity<Integer> subractnumber(@RequestBody Entity req)
	{
		return new ResponseEntity<>(Calculatorservice.sub(req.getA(),req.getB()),HttpStatus.OK);
	}
	
	@GetMapping("/mul")
	public ResponseEntity<Integer> multiplenumber(@RequestBody Entity req)
	{
		return new ResponseEntity<>(Calculatorservice.mul(req.getA(),req.getB()),HttpStatus.OK);
	}
	
	@GetMapping("/div")
	public ResponseEntity<Integer> divisonnumber(@RequestBody Entity req)
	{
		return new ResponseEntity<>(Calculatorservice.div(req.getA(),req.getB()),HttpStatus.ACCEPTED);
	}
	
	

}
