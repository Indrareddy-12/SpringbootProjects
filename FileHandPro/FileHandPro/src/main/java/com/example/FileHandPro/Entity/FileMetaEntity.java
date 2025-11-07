package com.example.FileHandPro.Entity;


import jakarta.persistence.*;

@Entity
@Table(name = "AFiles_MetaTable")
public class FileMetaEntity {

    @Id
    @SequenceGenerator(name = "file_11Seq",allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "file_11Seq")
    private Integer id;

    private String fileName;

    private String ContentType;

    private int fileSize;

    private String filePath;





    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getContentType() {
        return ContentType;
    }

    public void setContentType(String contentType) {
        ContentType = contentType;
    }

    public int getFileSize() {
        return fileSize;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public FileMetaEntity() {
        this.id = id;
        this.fileName = fileName;
       this. ContentType = ContentType;
        this.fileSize = fileSize;
        this.filePath = filePath;
    }
}
