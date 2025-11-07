package com.exam.MappingProject.FileHandling;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/file")
public class UpdateFile {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @PutMapping("/update/{file}")
    public ResponseEntity<String> updateFile(
            @PathVariable String file,
            @RequestParam("newFile") MultipartFile newFile) {

        try {
            // Build absolute path
            String projectPath = System.getProperty("user.dir");
            File existingFile = new File(projectPath, uploadDir + file);

            if (!existingFile.exists()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("File not found: " + file);
            }

            if (newFile.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("New file is empty");
            }

            // Replace existing file with new one
            newFile.transferTo(existingFile);

            return ResponseEntity.ok("File updated successfully: " + existingFile.getAbsolutePath());

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating file: " + e.getMessage());
        }
    }
}
