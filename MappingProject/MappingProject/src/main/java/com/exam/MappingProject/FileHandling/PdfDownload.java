package com.exam.MappingProject.FileHandling;

import jakarta.annotation.Resource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pdf")
public class PdfDownload {


    @GetMapping("/download")
    public ResponseEntity<ClassPathResource> downloadPdf(){

        ClassPathResource resource=new ClassPathResource("uploads/dummy.pdf");

        return ResponseEntity.ok().
                contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"sample.pdf\"")
                .body( resource);

    }

}
