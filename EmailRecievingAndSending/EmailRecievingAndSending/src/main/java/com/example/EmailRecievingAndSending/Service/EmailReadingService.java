package com.example.EmailRecievingAndSending.Service;

import jakarta.mail.*;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.search.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.Buffer;
import java.util.*;

@Service
public class EmailReadingService {

    @Value("${spring.receiver.host}")
    private String host;
    @Value("${spring.receiver.username}")
    private String username;
    @Value("${spring.receiver.password}")
    private String password;

    Properties properties = new Properties();

    public Store getConnectionForEmail() {

        properties.setProperty("mail.store.protocol", "imaps");

        Session session = Session.getInstance(properties);

        try {
            Store store = session.getStore("imaps");

            store.connect(host, username, password);

            return store;
        } catch (NoSuchProviderException e) {
            throw new RuntimeException(e);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    public void getFolders() {
        Store store = getConnectionForEmail();
        try {
            List<Folder> folderList = List.of(store.getDefaultFolder().list("*"));
            //System.out.println(folderList);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    //Read Unread Mails
    public void readInboxMessages() {

        Store store = getConnectionForEmail();

        try (Folder inbox = store.getFolder("INBOX")) {

            inbox.open(Folder.READ_ONLY);

            Message[] unreadMessages = inbox.search(new FlagTerm(new Flags(Flags.Flag.SEEN), true));
            System.out.println(unreadMessages.length);
            Arrays.stream(unreadMessages).limit(10).
                    forEach(message -> {
                        try {
                            System.out.println(message.getFrom()[0]);
                            System.out.println(message.getSubject());
                           processAttachments(message);
                        } catch (MessagingException ex) {
                            throw new RuntimeException(ex);
                        }
                    });


        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }


    public void getInfo() {

        try {
            Store store = getConnectionForEmail();

            Folder folder = store.getFolder("INBOX");

            folder.open(Folder.READ_ONLY);

            Address address = new InternetAddress("rahulneeli2003@gmail.com");

            FromTerm from = new FromTerm(address);

            Message[] messages = folder.search(from);

            System.out.println(messages.length);

            System.out.println();


        } catch (AddressException e) {
            throw new RuntimeException(e);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

    }

    //Read Spam Messages
    public void readSpamMessages() {

        Store store = getConnectionForEmail();

        try (Folder folder = store.getFolder("[Gmail]/Spam")) {

            folder.open(Folder.READ_ONLY);

            Message[] messages = folder.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));
            System.out.println(messages.length);
            Arrays.stream(messages).limit(10).
                    forEach(message -> {
                        try {
                            System.out.println(message.getFrom());

                            System.out.println(message.getSubject());

                        } catch (MessagingException e) {
                            throw new RuntimeException(e);
                        }

                    });


        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

    }

    //Read Drafted Mails
    public void readDraftMessages() {

        Store store = getConnectionForEmail();

        try (
                Folder folder = store.getFolder("[Gmail]/Drafts")) {

            folder.open(Folder.READ_ONLY);

            Message[] draftMails = folder.search(new FlagTerm(new Flags(Flags.Flag.SEEN), true));

            System.out.println(draftMails.length);
            Arrays.stream(draftMails).limit(10)
                    .forEach(message -> {
                        try {
                            System.out.println(message.getSubject());
                            System.out.println(message.getContentType());
                        } catch (MessagingException e) {
                            throw new RuntimeException(e);
                        }

                    });

        } catch (MessagingException e) {

            throw new RuntimeException(e);
        }
    }

    public void repliedMails() {

        Store store = getConnectionForEmail();

        try {
            Folder[] folders = store.getDefaultFolder().list("*");
            System.out.println(Arrays.toString(folders));
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

        try {
            Folder folder = store.getFolder("[Gmail]/Sent Mail");
            folder.open(Folder.READ_ONLY);

            Message[] repliedMsgs = folder.search(new FlagTerm(new Flags(Flags.Flag.ANSWERED), true));

            Arrays.stream(repliedMsgs).limit(10).forEach(messages -> {
                try {
                    System.out.println(messages.getSubject());
                    System.out.println(messages.getAllRecipients());
                } catch (MessagingException e) {
                    throw new RuntimeException(e);
                }

            });

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }


    }

    public void getSubjectRelatedMails() {

        Store store = getConnectionForEmail();

        SubjectTerm subjectTerm = new SubjectTerm("Payment");
        try {
            Folder folder = store.getFolder("INBOX");
            folder.open(Folder.READ_ONLY);
            Message[] messages = folder.search(subjectTerm);

            Arrays.stream(messages).skip(Math.max(0,messages.length-10)).
                    forEach(message -> {
                try {
                    System.out.println(message.getSubject());
                    System.out.println(message.getFrom());
                } catch (MessagingException e) {
                    throw new RuntimeException(e);
                }
            });


        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

    }


    public void getFromAddress(){

        Store store=getConnectionForEmail();
        try {
            Folder folder = store.getFolder("INBOX");
            folder.open(Folder.READ_ONLY);
            Address address=new InternetAddress("rahulneeli2003@gmail.com");
            SearchTerm fromTerm=new FromTerm(address);
            SearchTerm subjectTerm=new SubjectTerm("Important");
            SearchTerm finalTerm=new AndTerm(fromTerm,subjectTerm);
//            BodyTerm body=new BodyTerm();

            Message[] messages= folder.search(finalTerm);
            Arrays.stream(messages).
                    forEach(message -> {
                        try {
                            System.out.println(message.getSubject());
                            System.out.println(message.getReceivedDate());
                            System.out.println(message.getSize());
                        } catch (MessagingException e) {
                            throw new RuntimeException(e);
                        }


                    });
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

    }

    public void sendDateTerm(){

        Store store=getConnectionForEmail();

        try {
            Folder folder = store.getFolder("INBOX");
            folder.open(Folder.READ_ONLY);
            Calendar calendar=Calendar.getInstance();
            calendar.set(2025,Calendar.JULY,01);
            Date date=calendar.getTime();
            SentDateTerm sentDateTerm=new SentDateTerm(ComparisonTerm.GT,date);

            Message[] messages=folder.search(sentDateTerm);
            Arrays.stream(messages).limit(15).forEach(message -> {
                try {
                    System.out.println(Arrays.toString(message.getFrom()));
                    System.out.println(message.getSubject());
                } catch (MessagingException e) {
                    throw new RuntimeException(e);
                }

            });


        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

    }


    public void processAttachments(Message message){

        try{

       if(message.isMimeType("multipart/*")) {

           Multipart multipart=(Multipart) message.getContent();

           for(int i=0;i<multipart.getCount();i++){

               BodyPart bodyPart=multipart.getBodyPart(i);

               if(Part.ATTACHMENT.equalsIgnoreCase(bodyPart.getDisposition())){

                   saveAttachment(bodyPart);

               } else if(bodyPart.isMimeType("text/plane")) {
                   System.out.println("Plain text ---");
                   System.out.println();
                   System.out.println(bodyPart.getContent());
               }

           }

       }
       else {

           System.out.println("Plain Text-----");
           System.out.println(message.getContent());

       }

       } catch (MessagingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    private void saveAttachment(BodyPart bodyPart) {

        try {
            String fileName = bodyPart.getFileName();
            String root=System.getProperty("user.dir");
            File folder=new File("Attachments");
            File dest=new File(folder, root);
            File attachment=new File(dest,fileName);
            if(!dest.exists()){
                dest.mkdirs();
            }
            InputStream is=bodyPart.getInputStream();
            OutputStream os=new FileOutputStream(attachment);

            Buffer[] buffer=new Buffer[1024];
            int bytes=0;
            while ((bytes=is.read())!=-1){

                os.write(bytes);
            }

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
