package com.castelaofp.woof_api.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.castelaofp.woof_api.dto.DogDto;
import com.castelaofp.woof_api.repository.DogRepository;

import io.swagger.v3.oas.annotations.Operation;

/**
 * 
 */

@RestController
@RequestMapping("/api/woof")
public class WoofRestController {


	@Autowired
	DogRepository dogRepository;
	
	@Operation(summary = "Get all dogs")
	@GetMapping(value = "/dogs")
	public List<DogDto> findAll() {
		return dogRepository.getDogs();
	}

	



}
