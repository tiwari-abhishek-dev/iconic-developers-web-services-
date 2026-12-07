package com.minor.iconic_backend.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.util.List;
public class ContactRequest{
    @NotBlank(message="Name is required")
    @Size(max=50,message="Name cannot exceed 50 characters")
     private String name;

     @NotBlank(message="Email is required")
     @Email(message="Invalid Email address")
     private String email;

     @NotBlank(message="Please enter city name")
     @Size(max=20,message="City name too long")
     private String city;

     @NotBlank(message="Please enter your phone no")
      @Pattern( regexp = "^[0-9]{10}$", message = "Phone number must contain exactly 10 digits")
     
     private String phone_no;

     @Size(max=4,message="You can select maximum 4 services")
     List< @NotBlank(message="Please select service") String> SelectedEnquiry;

     
     @Size(max=20,message="Service is too long")
     private String otherService_enquiry;

      @NotBlank(message="Please enter your message")
     @Size(max=500,message="Message cannot exceed 500 characters")
     private String client_message;


    //  Getters and Setters for all inputs
    
     public void setName(String name){
        this.name=name;
     }
     public String getName(){
        return name;
     }

      public void setCity(String city){
        this.city=city;
     }
     public String getCity(){
        return city;
     }

      public void setPhone_no(String phone_no){
        this.phone_no=phone_no;
     }
     public String getPhone_no(){
        return phone_no;
     }

      public void setEmail(String email){
        this.email=email;
     }
     public String getEmail(){
        return email;
     }

      public void setOtherService_enquiry(String otherService_enquiry){
        this.otherService_enquiry=otherService_enquiry;
     }
     public String getOtherService_enquiry(){
        return otherService_enquiry;
     }

      public void setClient_message(String client_message){
        this.client_message=client_message;
     }
     public String getClient_message(){
        return client_message;
     }

     public void setSelectedEnquiry(List<String> SelectedEnquiry){
        this.SelectedEnquiry=SelectedEnquiry;
     }
     public List<String> getSelectedEnquiry(){
        return SelectedEnquiry;
     }
     


     

}