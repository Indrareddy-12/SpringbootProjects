package com.example.EmailRecievingAndSending.Controller;

import com.example.EmailRecievingAndSending.Service.*;
import jakarta.mail.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;

@RestController
@RequestMapping("/api")
public class EmailController {

    @Autowired
    private EmailReadingService readingService;

    private final EmailSendingService service;

    @Autowired
    private EmailReceivingService emailReceivingService;
    @Autowired
    private EmailReceivingPractice practice;

    public EmailController(EmailSendingService service) {
        this.service = service;
    }

    @PostMapping("/sendMail")
    private String sendEmail(@RequestParam String to,@RequestParam String subject,@RequestParam String body){

        service.sendMail(to,subject,body);

        return "Mail Sent Successfully";
    }

    @PostMapping("/attachment")
    private String sendMailWithAttachment(@RequestParam String to, @RequestParam String html, @RequestParam String subject, @RequestParam("file")MultipartFile file, @RequestParam HashMap<String,Object> model){

        service.sendMailWithAttachment(to,html,subject,file,model);

        return "Sent Mail WIth Attachment";

    }
    @GetMapping("/get")
    public void receiveMail(){

       practice.receive();
    }

    //Service
    @GetMapping("/unread")
    public void fetchUnreadMails(){

        readingService.readInboxMessages();
    }

    @GetMapping("/spam")
    public void readSpamMails(){
        readingService.readSpamMessages();
    }
    @GetMapping("/drafts")
    public void draftMessages(){
        readingService.readDraftMessages();
    }

    @GetMapping("/info")
    public void info(){
        readingService.getInfo();
    }
    @GetMapping("/rep")
    public void reply(){
        readingService.repliedMails();
    }

    @GetMapping("/subject")
      public void subjectTerm(){
        readingService.getSubjectRelatedMails();

 }

 @GetMapping("/fromTerm")
 public void getFromTerm(){
        readingService.getFromAddress();
 }

 @GetMapping("/sentDateTerm")
    public void sentDateTerm(){
        readingService.sendDateTerm();
 }
 @Autowired
 private EmailAttachmentsHandle emailAttachmentsHandle;

    @GetMapping("/attachments")
 public void saveAttachments(){
       emailAttachmentsHandle.processAttachments();
 }
/// ///////////////////////////////////////////////////////////////////////////////////////////////////////

    @Autowired
   private EmailAttachmentService emailAttachmentService;

    @GetMapping("/process")
    public void handleAttachments(){
        emailAttachmentService.processEmail();
    }

    @PostMapping("/inline")
    public String sendInline(@RequestParam String to){
        service.sendMailWithInline(to);
        return "Sent Inline Mail";

    }


}
