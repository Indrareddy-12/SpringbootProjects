package com.Files.FIlesPro.Controller;


import com.Files.FIlesPro.Entity.FileEntity;
import com.Files.FIlesPro.Repository.FileRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/file")
public class FileController {

    @Value("${file.upload-dir}")
    public String folder;

    @Autowired
    private FileRepository repo;

    @PostMapping("/upload")
    public ResponseEntity<String> createFile(@RequestParam("file1") MultipartFile file) throws IOException {

           if(file.isEmpty()){

               throw new RuntimeException("File is Empty");
           }
//
//        String path= System.getProperty("user.dir");
//
//       File absolutePath=new File(path,folder);
//
//        if(!absolutePath.exists())
//        {
//            Files.createDirectories(absolutePath.toPath());
//        }
//        File destination=new File(absolutePath,file.getOriginalFilename());
//
//       file.transferTo(destination);

        String uniqueId= UUID.randomUUID().toString();

         String name=uniqueId+"_"+file.getOriginalFilename();

        FileEntity fileEntity=new FileEntity();

         fileEntity.setName(name);


        fileEntity.setContentType(fileEntity.getContentType());

         fileEntity.setSize(file.getSize());


            repo.save(fileEntity);
        return  ResponseEntity.ok(fileEntity.getId()+fileEntity.getName()+fileEntity.getContentType());

    }

    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> downloadFile(@PathVariable Integer id) {
        FileEntity fileEntity = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found with id " + id));

        if (fileEntity.getContent() == null) {
            throw new RuntimeException("File content is empty for id " + id);
        }

        String contentType = fileEntity.getContentType();
        if (contentType == null || contentType.isEmpty()) {
            contentType = "application/octet-stream";
        }

        InputStreamResource resource = new InputStreamResource(
                new ByteArrayInputStream(fileEntity.getContent())
        );

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileEntity.getName() + "\"")
                .contentType(MediaType.parseMediaType(contentType))
                .contentLength(fileEntity.getSize())
                .body(resource);
    }



    @GetMapping("/read/{file}")
    public ResponseEntity<byte[]> ReadFile(@PathVariable String file) throws IOException {

        String root=System.getProperty("user.dir");

        File path=new File(root,folder);

        File absolutePath=new File(path,file);

          if(!absolutePath.exists() && !absolutePath.canRead()){
                   return (ResponseEntity<byte[]>) ResponseEntity.status(HttpStatus.NOT_FOUND);

    }
        InputStream is=new BufferedInputStream(new FileInputStream(absolutePath));

     byte[] content= is.readAllBytes();

          return ResponseEntity.ok().body(content);

    }

    @PutMapping("/update/{filename}")
    public ResponseEntity<String>  UpdateFile(@RequestParam("file")
                                                  MultipartFile newFile,@PathVariable String filename) throws IOException {

        String root=System.getProperty("user.dir");


        File existingFile=new File(root,folder+File.separator+filename);
        if(!existingFile.exists()){
            return ResponseEntity.badRequest().body("Not Found File with that Name");
        }

      newFile.transferTo(existingFile);

        return ResponseEntity.ok().body("Update Success"+newFile.getOriginalFilename());



    }


}
