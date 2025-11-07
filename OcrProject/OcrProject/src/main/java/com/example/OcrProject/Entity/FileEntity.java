//package com.example.OcrProject.Entity;
//
//import jakarta.persistence.*;
//import org.springframework.web.multipart.MultipartFile;
//
//@Entity
//@Table(name="AFile_T")
//public class FileEntity {
//    @Id
//    @SequenceGenerator(name = "seqq",allocationSize = 1)
//    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seqq")
//    private int id;
//
//    private String name;
//    @Lob
//    private MultipartFile file;
//
//
//
//    public FileEntity(int id, String name, MultipartFile file) {
//        this.id = id;
//        this.name = name;
//        this.file = file;
//    }
//
//    public FileEntity() {
//    }
//}
