package com.example.EmailRecievingAndSending.Service;

import jakarta.annotation.PostConstruct;
import jakarta.mail.*;
import jakarta.mail.search.FlagTerm;
import org.apache.tomcat.util.net.openssl.ciphers.Protocol;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Arrays;
import java.util.Properties;

@Service
public class EmailReceivingService {


    @Value("${spring.receiver.host}")
    private String host;
    @Value("${spring.receiver.username}")
    private String username;
    @Value("${spring.receiver.password}")
    private String password;


    public void receiveMail(){

          Properties properties = new Properties();

          properties.put("mail.store.protocol", "imap");


         try(Store store=Session.getInstance(properties).getStore("imaps")){

             store.connect(host,username,password);


          try(Folder inbox= store.getFolder("[Gmail]/Spam")){
          inbox.open(Folder.READ_ONLY);

          Message [] messages= inbox.search(new FlagTerm( new Flags(Flags.Flag.SEEN),false));
              System.out.println("found "+messages.length+" unread messages");

              Arrays.stream(messages).limit(2).
                      forEach(message -> {
                          try {
                              System.out.println(message.getSubject());
                          } catch (MessagingException e) {
                              throw new RuntimeException(e);
                          }
                      });

      } catch (NoSuchProviderException e) {
          throw new RuntimeException(e);
      } catch (MessagingException e) {
          throw new RuntimeException(e);
      }


    } catch (NoSuchProviderException e) {
             throw new RuntimeException(e);
         } catch (MessagingException e) {
             throw new RuntimeException(e);
         }


    }
}
