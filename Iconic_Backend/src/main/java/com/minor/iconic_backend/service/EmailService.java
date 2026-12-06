package com.minor.iconic_backend.service;
import com.minor.iconic_backend.dto.ContactRequest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

@Service
public class EmailService{
    private final JavaMailSender mailSender;
    
    @Value("${app.mail.from}")
    private String fromEmail;
    public EmailService(JavaMailSender mailSender){
        this.mailSender=mailSender;
    }

    public void sendContactEmail(ContactRequest request){
        SimpleMailMessage mail=new SimpleMailMessage();
        mail.setFrom(fromEmail);
        mail.setTo("guptaayush27012005@gmail.com");
        mail.setSubject("Client Message");
        mail.setText("You received a new Client Message from your Iconic Website.\n\n"
        +"Name: "+request.getName()+"\n"+"City: "+request.getCity()+"\n"+"Email: "+request.getEmail()+"\n"+"Phone No: "+request.getPhone_no()+"\n"+"Enquiring For: "+request.getSelectedEnquiry()+"\n"+"OtherService_enquiry: "+request.getOtherService_enquiry()+"\n"+"Client_message: "+request.getClient_message());
        mailSender.send(mail);
    }
}