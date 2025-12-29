package com.db.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.db.model.FileData;
import com.db.repository.FileDataRepository;

@Service
public class FileDataService {
	 @Autowired
	 private FileDataRepository fileDataRepository;
	
	 	public FileData saveData(FileData save) {
	 		// TODO Auto-generated method stub
	 		return fileDataRepository.save(save);
	 	}

}
