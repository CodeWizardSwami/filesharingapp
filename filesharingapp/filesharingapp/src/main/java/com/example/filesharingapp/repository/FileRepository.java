package com.example.filesharingapp.repository;

import java.time.LocalDateTime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.filesharingapp.entity.FileEntity;
import java.util.List;
@Repository
public interface FileRepository  extends JpaRepository<FileEntity,Integer > {
List<FileEntity> findByExpiryTimeBefore(LocalDateTime now);
    
}
