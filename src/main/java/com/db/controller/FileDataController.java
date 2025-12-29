package com.db.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.db.model.FileData;
import com.db.service.FileDataService;

import tools.jackson.databind.ObjectMapper;

@RestController
public class FileDataController {
	
    @Autowired
	private FileDataService service;
    @PostMapping("/upload")
	public String save(@RequestPart("image") MultipartFile image, @RequestPart("pdf") MultipartFile pdf)
			throws IOException {
		
		//ObjectMapper mapper=new ObjectMapper();
		//FileData value = mapper.readValue(save, FileData.class);
    	FileData data=new FileData();
		data.setImage(image.getBytes());
		data.setPdf(pdf.getBytes());
		service.saveData(data);
		return "Sed SucessFully";

	}
}
