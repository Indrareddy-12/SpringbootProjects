package com.example.FileHandPro.Service;


import com.example.FileHandPro.Entity.FileMetaEntity;
import com.example.FileHandPro.ExceptionHAndling.ResourceNotFoundException;
import com.example.FileHandPro.ExceptionHAndling.UnableToDelete;
import com.example.FileHandPro.Repository.FileRepository;
import com.example.FileHandPro.Response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.List;
import java.util.UUID;

@Service
public class FileService {

    @Value("${file.upload-dir}")
    private String folder;
@Autowired
    private FileRepository repo;

    public FileMetaEntity UploadFile(MultipartFile file) throws IOException {

        FileMetaEntity entity=new FileMetaEntity();

        String uniqueName= UUID.randomUUID().toString().substring(0,4)+"_"+file.getOriginalFilename();
        File parentFolder =new File(folder);

        File destination=new File(folder,file.getOriginalFilename());

        if(!parentFolder.exists()){

            parentFolder.mkdirs();
        }
       try(FileOutputStream os=new FileOutputStream(destination)){

           os.write(file.getBytes());

       }
       entity.setFileName(uniqueName);
       entity.setContentType(file.getContentType());
       entity.setFileSize((int) file.getSize());
       entity.setFilePath(destination.getAbsolutePath());

       return repo.save(entity);

    }

    public FileMetaEntity getFileById(Integer id){

        FileMetaEntity entity=repo.findById(id).orElseThrow(()->
                new ResourceNotFoundException("Cannot Find with the id"));
        return entity;

    }

    public void deleteFileById(Integer id) {

        FileMetaEntity entity = repo.findById(id).orElseThrow((() ->
                new UnableToDelete("Cannot Delete")));
        repo.delete(entity);
try {
    File uploadDir = new File(folder);
    if (!uploadDir.exists()) {
        throw new ResourceNotFoundException("Directory not found");
    }
    File fileToDelete = new File(entity.getFilePath());
    if (!fileToDelete.exists()) {
        throw new ResourceNotFoundException("file not found to delete");
    }
   boolean success= fileToDelete.delete();
    if(success){
        return;
    }

} catch (ResourceNotFoundException e) {
    throw new ResourceNotFoundException("Cannot Find File to delete");
}

    }

    public List<FileMetaEntity> getAll(){

        return repo.findAll();

    }










    public FileService() {
    }

    public FileService(FileRepository repo) {
        this.repo = repo;
    }
}
