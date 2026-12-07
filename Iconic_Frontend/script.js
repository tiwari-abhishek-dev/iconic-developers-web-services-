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
    alert("Please enter your name!!");
    return;
   }
   if(email==="")
   {
    alert("Please enter your email!!");
    return;
   }
   if(phone_no==="")
    {
        alert("Please enter your phone number!!");
        return;
    }
    if(city==="")
    {
        alert("Please enter your city name!!");
        return;
    }
    if(Client_message==="")
    {
        alert("Please enter you wants to tell us through message..");
        return;
    }

    const formData=new FormData(this);
    const selected=formData.getAll("enquiry");

    if(selected.length=== 0)
    {
        alert("Please select at least one Enquiry for!!");
    }

    
    if(other_services.checked && OtherService_enquiry===""){
        alert("Please describe your other service enquiry!!");
        return;
    }
    
    
    
    // json data for requesting 
    const Contact_data={
        name:name,
        email:email,
        city:city,
        phone_no:phone_no,
        SelectedEnquiry:selected,
        otherService_enquiry:other_services.checked?OtherService_enquiry:null,
        client_message:Client_message

    };
    
    //function for show message in dashboard success of failed
    function showMessage(message,type){
        let messageTimer;
        clearTimeout(messageTimer);

        formMessage.textContent=message;

        formMessage.className=type;
        messageTimer= setTimeout(()=> {
            formMessage.textContent="";
        },5000);
    }

    //try for sending request to backend through axios
    try{
        sendMessageBtn.textContent.disabled=true;
        sendMessageBtn.textContent="Sending....";
       

        const response=await axios.post("http://localhost:9595/api/contact",Contact_data);
        
        showMessage(response.data.message,"success");
       
        contact_form.reset();


    }catch(error){
        console.error(error);
        showMessage("Unable to send message.Please try again!","error");
        
    }finally{
        sendMessageBtn.disabled=false;
        sendMessageBtn.textContent="Submit";
        
    }
    
});