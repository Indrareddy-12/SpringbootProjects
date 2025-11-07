package com.example.OcrProject.Service;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

@Service
public class FileService {

    public ResponseEntity<String> uploadFile(MultipartFile file) throws IOException {
        String uploads="";
        String root=System.getProperty("user.dir").toString();
        File absolute= new File(root,uploads);
        if(!absolute.exists()){
            absolute.mkdir();
        }
        File destination=new File(absolute,file.getOriginalFilename());

        file.transferTo(destination);
        return ResponseEntity.ok().body("Upload Success");
    }

    public String readText() throws TesseractException, IOException {

        String res="";
        Tesseract obj=new Tesseract();
        obj.setDatapath("C:\\Users\\Sreenivas Bandaru\\Desktop\\tesseract-main\\tesseract-main\\tessdata");
        obj.setLanguage("eng");
        String root=System.getProperty("user.dir");
        File folder=new File(root,"OcrProject");
        File target=new File(folder,"images1111.png");
        BufferedImage result= ImageIO.read(target);
        return obj.doOCR(result);



    }

}
