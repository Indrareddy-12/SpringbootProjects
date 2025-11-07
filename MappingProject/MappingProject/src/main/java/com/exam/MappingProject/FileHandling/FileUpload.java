package com.exam.MappingProject.FileHandling;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/file")
public class FileUpload {


    @Value("${file.upload-dir}")
    private String uploadDir;

    @PostMapping("/upload")
    public String FileUpload(@RequestParam("file") MultipartFile file) throws IOException {
        try {
            if (file.isEmpty()) {
                return "File is Empty";
            }

            String projectPath = System.getProperty("user.dir");// Root of your project

            File folder = new File(projectPath, uploadDir);

                if (!folder.exists() && !folder.mkdirs()) {
                  return "Couldnot create";
                }
                File destination=new File(folder,file.getOriginalFilename());
                file.transferTo(destination);
                return "Upload Success"+destination.getAbsolutePath();


        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
