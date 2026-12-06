console.log("axios= ", typeof axios);

const textarea=document.getElementById("textarea");
const count=document.getElementById("count");
const maxLength=textarea.maxLength;

textarea.addEventListener("input",function(){
    //const remaining=maxLength - textarea.value.length;
    //count.textContent=remaining;
    count.textContent=textarea.value.length;
    
});

//js for, if user click other services 
const other_services=document.getElementById("other_services");
const otherService_panel=document.getElementById("otherService_panel");

other_services.addEventListener("change",function(){
    
    if(other_services.checked){
        otherService_panel.style.display="block";
        
    }
    else{
        otherService_panel.style.display="none";
    }
   
});



// js for receiving inputs from contact section
const contact_form=document.getElementById("contact_form");
const sendMessageBtn=document.getElementById("submit");
const formMessage=document.getElementById("formMessage");
contact_form.addEventListener("submit", async function(event){
    event.preventDefault();
   const name=document.getElementById("name").value.trim();
   const email=document.getElementById("email").value.trim();
   const phone_no=document.getElementById("phone_number").value.trim();
   const city=document.getElementById("city").value.trim();
   const OtherService_enquiry= document.getElementById("otherService_input").value.trim();
   const Client_message=textarea.value.trim();
   
   if(name==="")
   {
    formMessage.textContent="Please enter your name!!";
    return;
   }
   if(email==="")
   {
    formMessage.textContent="Please enter your email!!";
    return;
   }
   if(phone_no==="")
    {
        formMessage.textContent="Please enter your name!!";
        return;
    }
    if(city==="")
    {
        formMessage.textContent="Please enter your name!!";
        return;
    }

    if(other_services.checked){
         if(otherService_input==="")
    {
        formMessage.textContent="Please describe your other service enquiry!!";
        return;
    }
    }
    
    const formData=new FormData(this);
    const selected=formData.getAll("enquiry");

    // json data for requesting 
    const Contact_data={
        name:name,
        email:email,
        city:city,
        phone_no:phone_no,
        checkbox_selected:selected,
        otherService_enquiry:OtherService_enquiry,
        client_message:Client_message

    };

    try{
        sendMessageBtn.textContent.disabled=true;
        sendMessageBtn.textContent="Sending....";

        const response=await axios.post("http://localhost:9595/api/contact",Contact_data);
        formMessage.textContent=response.data;
        contact_form.reset();


    }catch(error){
        console.error(error);
        formMessage.textContent="Unable to send message.Please try again."
    }finally{
        sendMessageBtn.disabled=false;
        sendMessageBtn.textContent="Submit";
    }
    
});