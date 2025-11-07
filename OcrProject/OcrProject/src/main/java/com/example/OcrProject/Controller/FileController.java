package com.example.OcrProject.Controller;

import com.example.OcrProject.Service.FileService;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
public class FileController {

    private FileService service;

    @PostMapping
    public ResponseEntity<String> upload(@RequestParam("file")MultipartFile file) throws IOException {

        return service.uploadFile(file);
    }

    @GetMapping
    public String readFile() throws TesseractException, IOException {
        return service.readText();
    }

    public FileController(FileService service) {
        this.service = service;
    }
}
