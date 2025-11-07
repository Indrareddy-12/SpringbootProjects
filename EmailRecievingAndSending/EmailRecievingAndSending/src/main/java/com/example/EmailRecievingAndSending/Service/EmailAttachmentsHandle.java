package com.example.EmailRecievingAndSending.Service;

import jakarta.mail.*;
import jakarta.mail.search.FlagTerm;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.Arrays;

@Service
public class EmailAttachmentsHandle {

    private final EmailReadingService readingService;

    public EmailAttachmentsHandle(EmailReadingService readingService) {
        this.readingService = readingService;
    }

    public void processAttachments() {
        Store store = readingService.getConnectionForEmail();

        try {
            Folder folder = store.getFolder("INBOX");
            folder.open(Folder.READ_ONLY);

            Message[] messages = folder.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));
            System.out.println("Total Messages: " + messages.length);
            System.out.println();
            System.out.println("Fetching Recent 2 Messages");

            Arrays.stream(messages)
                    .skip(Math.max(0, messages.length )- 10)
                    .forEach(message -> {
                        try {
                            System.out.println("From: " + Arrays.toString(message.getFrom()));
                            System.out.println("Subject: " + message.getSubject());
                            handleAttachments(message);

                            System.out.println();
                            System.out.println();
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    });

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    public void handleAttachments(Message message) {
        try {
            if (message.isMimeType("multipart/*")) {
                Multipart multipart = (Multipart) message.getContent();

                for (int i = 0; i < multipart.getCount(); i++) {
                    BodyPart bodyPart = multipart.getBodyPart(i);


                    if (Part.ATTACHMENT.equalsIgnoreCase(bodyPart.getDisposition())) {
                        saveAttachment(bodyPart);
                    }
                    else if (Part.INLINE.equalsIgnoreCase(bodyPart.getDisposition())
                            && bodyPart.isMimeType("image/*")) {
                        System.out.println("Inline Image Found: " + bodyPart.getFileName());
                        saveAttachment(bodyPart);
                    }

                    else if (bodyPart.isMimeType("text/plain")) {
                        System.out.println("Plain Text Body--");
                        System.out.println(bodyPart.getContent());
                    }
                    else if(bodyPart.isMimeType("image/*")){
                        System.out.println("Image File");
                        saveAttachment(bodyPart);
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private String saveAttachment(BodyPart bodyPart) throws MessagingException, IOException {
        String fileName = bodyPart.getFileName();
        if (fileName == null) {
            fileName = "unknown_attachment";
        }

       File storageDir = new File("./Attachments");

            storageDir.mkdirs();


        File destination = new File(storageDir, fileName);
        System.out.println("Saving Attachment: " + fileName);

        try (InputStream is = bodyPart.getInputStream();
             FileOutputStream os = new FileOutputStream(destination)) {
            byte[] buffer = new byte[1024];
            int read;
            while ((read = is.read(buffer)) != -1) {
                os.write(buffer, 0, read);
            }
        }

        System.out.println("Saved at: " + destination.getAbsolutePath());
        return fileName;
    }
}
