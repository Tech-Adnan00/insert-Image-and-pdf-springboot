package com.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.db.model.FileData;

public interface FileDataRepository extends JpaRepository<FileData, Integer> {

}
