package com.multiappklyxty.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.multiappklyxty.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.multiappklyxty.domain.Builder;
import com.multiappklyxty.dto.BuilderDTO;
import com.multiappklyxty.dto.BuilderSearchDTO;
import com.multiappklyxty.dto.BuilderPageDTO;
import com.multiappklyxty.service.BuilderService;
import com.multiappklyxty.dto.common.RequestDTO;
import com.multiappklyxty.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/builder")
@RestController
public class BuilderController {

	private final static Logger logger = LoggerFactory.getLogger(BuilderController.class);

	@Autowired
	BuilderService builderService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Builder> getAll() {

		List<Builder> builders = builderService.findAll();
		
		return builders;	
	}

	@GetMapping(value = "/{builderId}")
	@ResponseBody
	public BuilderDTO getBuilder(@PathVariable Integer builderId) {
		
		return (builderService.getBuilderDTOById(builderId));
	}

 	@RequestMapping(value = "/addBuilder", method = RequestMethod.POST)
	public ResponseEntity<?> addBuilder(@RequestBody BuilderDTO builderDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = builderService.addBuilder(builderDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/builders")
	public ResponseEntity<BuilderPageDTO> getBuilders(BuilderSearchDTO builderSearchDTO) {
 
		return builderService.getBuilders(builderSearchDTO);
	}	

	@RequestMapping(value = "/updateBuilder", method = RequestMethod.POST)
	public ResponseEntity<?> updateBuilder(@RequestBody BuilderDTO builderDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = builderService.updateBuilder(builderDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
