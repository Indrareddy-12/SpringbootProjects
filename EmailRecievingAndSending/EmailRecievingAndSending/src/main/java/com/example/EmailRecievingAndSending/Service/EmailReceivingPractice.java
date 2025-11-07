package com.example.EmailRecievingAndSending.Service;

import jakarta.mail.*;
import jakarta.mail.search.FlagTerm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Arrays;
import java.util.Properties;

@Service
public class EmailReceivingPractice {

    @Value("${spring.receiver.host}")
    private String host;
    @Value("${spring.receiver.username}")
    private String username;
    @Value("${spring.receiver.password}")
    private String password;
    @Value("${spring.receiver.properties")
    private String properties;

    public void receive() {


        Properties properties = new Properties();

        properties.setProperty("mail.store.protocol", "imaps");

        Session session = Session.getInstance(properties);

        try (Store store = session.getStore("imaps")) {

            store.connect(host, username, password);

            Folder inbox = store.getFolder("INBOX");

            inbox.open(Folder.READ_ONLY);

            Message[] messages = inbox.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));

            Folder[] listofFolder = store.getDefaultFolder().list("*");

          System.out.println(Arrays.toString(listofFolder));

            System.out.println(Arrays.stream(messages).count());
            Arrays.stream(messages).limit(3).
                    forEach(message -> {
                        try {
                            System.out.println(message.getSubject());
                           extractBody(message);

                        } catch (MessagingException e) {
                            throw new RuntimeException(e);
                        }
                    });


        } catch (NoSuchProviderException e) {
            throw new RuntimeException(e);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }


    }
    public void readSubject(){



    }




    public void extractBody(Message message) {
        StringBuilder sb=new StringBuilder();
        try {
            Object content = message.getContent();
            if(content instanceof  String) {
                sb.append(content.toString());
            }else {
                System.out.println("Not A String Content");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
        System.out.println(sb);
    }
}
