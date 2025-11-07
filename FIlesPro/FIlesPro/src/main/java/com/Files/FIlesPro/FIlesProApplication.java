package com.Files.FIlesPro;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.*;
import java.util.Iterator;

@SpringBootApplication
public class FIlesProApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(FIlesProApplication.class, args);

    }

    @Override
    public void run(String... args) throws Exception {

        StringBuffer sb = new StringBuffer();

        String root = System.getProperty("user.dir");

        File folder = new File(root, "files");

        if (!folder.exists()) {
            boolean created = folder.mkdirs();
            System.out.println("Folder Created" + folder.getAbsolutePath());
        } else {
            System.out.print("Folder Already Exists");

        }

        File file = new File(root, "example.txt");
        file.createNewFile();

        FileWriter write = new FileWriter(file);


        write.write("Helllo welcome to this file");
        write.close();

        BufferedReader br = new BufferedReader(new FileReader(file));
        try {
            int data = br.read();
            while (data != -1) {
                System.out.print((char) data);
                data = br.read();
            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

