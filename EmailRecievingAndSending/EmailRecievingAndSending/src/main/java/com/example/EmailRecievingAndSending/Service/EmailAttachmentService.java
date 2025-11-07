package com.example.EmailRecievingAndSending.Service;

import jakarta.mail.*;
import jakarta.mail.search.FlagTerm;
import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Arrays;

@Service
public class EmailAttachmentService {

    private final EmailReadingService readingService;

    public EmailAttachmentService(EmailReadingService readingService) {
        this.readingService = readingService;
    }

    public void processEmail(){

        Store store=readingService.getConnectionForEmail();
        try {
            Folder folder = store.getFolder("INBOX");
            folder.open(Folder.READ_ONLY);

            Message[] messages= folder.search(new FlagTerm(new Flags(Flags.Flag.SEEN),false));
            System.out.println("Total Mails in Inbox is "+messages.length);
            System.out.println("Fetching recent 2 messages ---");
            Arrays.stream(messages).skip(Math.max(0, (messages.length)-15)).forEach(message -> {
                try {
                    System.out.println("From : "+Arrays.toString(message.getFrom()));
                    System.out.println("Subject :"+ message.getSubject());
                    System.out.println("Body :->");
                    handleAttachments(message);
                    System.out.println("----------------------------------------------------------------------------------");

                } catch (MessagingException e) {
                    throw new RuntimeException(e);
                }

            });
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }


    }

    private void handleAttachments(Message message) {

        try {
            if (message.isMimeType("multipart/*")) {

                Multipart multipart=(Multipart) message.getContent();

                for(int i=0;i< multipart.getCount();i++){

                    BodyPart bodyPart= multipart.getBodyPart(i);
                    String dispostion= bodyPart.getDisposition();

                    if(Part.ATTACHMENT.equalsIgnoreCase(dispostion)){
                        System.out.println("Attachment File");

                        String saveAttachmentFile=saveAttachmentFile(bodyPart);
                        System.out.println("saved at "+saveAttachmentFile);

                    } else if (Part.INLINE.equalsIgnoreCase(dispostion)) {
                        System.out.println("Inline file");

                       String saveAttachment= saveAttachmentFile(bodyPart);
                        System.out.println("Saved at "+saveAttachment);

                    } else if (bodyPart.isMimeType("image/*")) {
                        System.out.println("Image File");

                        String saved=saveAttachmentFile(bodyPart);
                        System.out.println("Saved at "+saved);

                    } else if (bodyPart.isMimeType("text/plain")) {
                        System.out.println("Plain Text---");
                        System.out.println(bodyPart.getContent());
                    }
                    else if (bodyPart.isMimeType("text/html")) {
                        String html = (String) bodyPart.getContent();
                        String plainText = Jsoup.parse(html).text();
                        System.out.println("HTML Body: " + plainText);
                    }

                    else if (bodyPart.isMimeType("multipart/*")){

                        handleNestedAttachments((Multipart)bodyPart.getContent());
                    }

                }

            }
            if(message.isMimeType("text/plain")){

                System.out.println("Plain Text---");

                System.out.println(message.getContent());
            }

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void handleNestedAttachments(Multipart multipart) throws MessagingException {

        for(int i=0;i< multipart.getCount();i++) {

            BodyPart bodyPart = multipart.getBodyPart(i);
            if (bodyPart.isMimeType("multipart/*")) {

                if (Part.ATTACHMENT.equalsIgnoreCase(bodyPart.getDisposition())) {
                    saveAttachmentFile(bodyPart);
                    System.out.println("saved at " + bodyPart.getFileName());
                }

            }
          else if(bodyPart.isMimeType("image/*")){

                System.out.println("Image Attachment");
                saveAttachmentFile(bodyPart);
                System.out.println("Saved at "+bodyPart.getFileName());

            }

        }
    }
    private String saveAttachmentFile(BodyPart bodyPart) {

        //using NIO package
        try {
            Path folder = Paths.get("./Email");
            String fileName= bodyPart.getFileName();

            if(fileName==null){

                fileName="Unknown"+System.currentTimeMillis();
            }
            if(!Files.exists(folder)){
                Files.createDirectories(folder);
            }

            Path destination = folder.resolve(fileName);


        try(InputStream is=bodyPart.getInputStream()){

            Files.copy(is,destination, StandardCopyOption.REPLACE_EXISTING);

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return destination.toString();
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        //USING IO PACKAGE
//        File folder =new File("./Email_Files");
//                if(!folder.exists()){
//
//                    folder.mkdirs();
//
//                }
//                try {
//                    File destination = new File(folder, bodyPart.getFileName());
//
//                    InputStream is=bodyPart.getInputStream();
//                    OutputStream os=new FileOutputStream(destination);
//
//                    int readBytes=0;
//                    byte[] buffer=new byte[1024];
//
//                    while((readBytes=is.read(buffer))!=-1){
//
//                        os.write(buffer,0,readBytes);
//
//                    }
//                    is.close();
//                    os.close();
//
//                    return "File save at"+destination;
//
//                } catch (MessagingException e) {
//                    throw new RuntimeException(e);
//                } catch (IOException e) {
//                    throw new RuntimeException(e);
//                }


    }


}
