package com.Files.FIlesPro.Entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "FILES_TABLE")
public class FileEntity {

    @Id
    @SequenceGenerator(name = "file_seq",allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "file_seq")
    private Integer id;

    @Column(name = "FILE_NAME")
    private String name;
   @Column
    private  String contentType;

   @Lob
   @Column(name = "content")
   @JsonProperty
   private byte[] content;







    public byte[] getContent() {
        return content;
    }

    public void setContent(byte[] content) {
        this.content = content;
    }

    public FileEntity(byte[] content) {
        this.content = content;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }





    @Column(name = "FILE_SIZE")
    private long size;






    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public FileEntity() {
    }

    public FileEntity(Integer id, String name,  long size) {
        this.id = id;
        this.name = name;

        this.size = size;
    }
}
