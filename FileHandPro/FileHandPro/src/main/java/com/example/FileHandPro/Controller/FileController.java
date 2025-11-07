package com.example.FileHandPro.Controller;


import com.example.FileHandPro.Entity.FileMetaEntity;
import com.example.FileHandPro.Response.ApiResponse;
import com.example.FileHandPro.Service.FileService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.List;

@RestController
@RequestMapping("/file")
public class FileController {

    private FileService service;

    @PostMapping("/upload")
    public ResponseEntity<FileMetaEntity> upload(@RequestParam("file")MultipartFile [] file) throws IOException {

        FileMetaEntity entity=new FileMetaEntity();
        for(MultipartFile f:file) {
   entity = service.UploadFile(f);
  }
        return ResponseEntity.ok().body(entity);

    }

    @GetMapping("download/{id}")
    public  void downloadFile(@PathVariable Integer id, HttpServletResponse response) {

        FileMetaEntity entity = service.getFileById(id);

        String destination = entity.getFilePath();

        response.setHeader("content-Disposition", "attachment; FileName :" + entity.getFileName());
        response.setContentType(entity.getContentType());
        response.setContentLengthLong(entity.getFileSize());


        try (InputStream is = new FileInputStream(destination);

             OutputStream os = response.getOutputStream()) {
            byte[] b = new byte[1024];

            int length = 0;

            while ((length = is.read(b)) > 0) {

                os.write(b, 0, length);
            }
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @DeleteMapping("/delete/{id}")
    public  void deleteFile(@PathVariable Integer id){
       service.deleteFileById(id);

    }

    @GetMapping("/{name}")
    public void getFileinBrowser(@PathVariable String name){


    }




    @GetMapping("/all")
    public ResponseEntity<List<FileMetaEntity>> getAll(){
        return ResponseEntity.ok().body(service.getAll());

    }




    public FileController(FileService service) {
        this.service = service;
    }
}
