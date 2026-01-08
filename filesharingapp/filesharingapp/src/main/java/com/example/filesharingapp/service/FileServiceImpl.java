package com.example.filesharingapp.service;



import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Optional;
import org.springframework.http.HttpHeaders;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import com.example.filesharingapp.entity.FileEntity;
import com.example.filesharingapp.model.FileModel;
import com.example.filesharingapp.exception.FileNotFoundException;
import com.example.filesharingapp.repository.FileRepository;

@Service
public class FileServiceImpl implements FileService{

    @Autowired
    private FileRepository fileRepository;
    private FileModel converToModel(FileEntity entity){
      FileModel model= new FileModel();
      BeanUtils.copyProperties(entity, model);
      return model;
    }

    @Override
    public List<FileModel> getAll() {
      List<FileEntity>entities= fileRepository.findAll();
      return entities.stream().map(this::converToModel).collect(Collectors.toList());

    }

    @Override
    public ResponseEntity<?> uploadFile(MultipartFile file, String uploadedBy) throws IOException {
        FileEntity entity = new FileEntity();
        entity.setFileName(file.getOriginalFilename());
        entity.setUploadedBy(uploadedBy);
        entity.setExpiryTime(LocalDateTime.now().plusDays(1));
        entity.setUploadTime(LocalDateTime.now());
        entity.setFiteData(file.getBytes());
        fileRepository.save(entity);
        return ResponseEntity.ok().body(converToModel(entity));
    }

    @Override
    public ResponseEntity<?> shareFile(int id) {
        Optional <FileEntity> fileEntity = fileRepository.findById(id);
        if(fileEntity.isPresent()){
            FileEntity file = fileEntity.get();
            FileModel fileModel = new FileModel();
            BeanUtils.copyProperties(file, fileModel);
            return ResponseEntity.ok().body(fileModel);
 }
 else{
     throw new FileNotFoundException("File not found");
 }
}
        
        


@Override
@org.springframework.transaction.annotation.Transactional
public ResponseEntity<?> deleteFile(int id) {
    Optional<FileEntity> entity = fileRepository.findById(id);
    if (entity.isPresent()) {
        fileRepository.deleteById(id); // THIS PERFORMS THE ACTUAL DELETE
        return ResponseEntity.ok().body("Deleted");
    } else {
        throw new FileNotFoundException("File not found");
    }
}
    
    @Override
public ResponseEntity<?> getFile(int id) {
    Optional<FileEntity> entity = fileRepository.findById(id);
    if (entity.isPresent()) {
        FileEntity fileEntity = entity.get();
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileEntity.getFileName() + "\"")
            .header(HttpHeaders.CONTENT_TYPE, "application/octet-stream")
            .body(fileEntity.getFiteData()); // Ensure this is the byte[]
    }
    throw new FileNotFoundException("File not found");
}
}
