async function doLogin() {

    const username = document.getElementById("username").value;
    const password = document.getElementById("pass").value;
    const warningMessage = document.getElementById("LoginWarningMessage");
    const errorMessage = document.getElementById("LoginErrorMessage");

    //To avoid duplicad messages
    warningMessage.hidden = true;
    errorMessage.hidden = true;

   fetch('http://localhost:8080/doLogin', {
    method: 'POST',
    credentials: 'include',
    headers: {
        'Content-Type': 'application/json'
    },
    body: JSON.stringify({ username, password })
    
  }).then(response => {
      // Get JSON body
    return response.json();
  
  }).then(data => {
     if(data.statusCode!== "200"){
        warningMessage.textContent = data.message;
        warningMessage.hidden = false;
      }
      else{
        document.cookie = `username=${username};path=/; max-age=86400; SameSite=Lax`;
        document.cookie = `sessionToken=${data.sessionToken};path=/; max-age=86400; SameSite=Lax`;
        window.location.href = "../mainPage/main.html";
      }
     console.log("Response body:", data);
  console.log("Cookies in JS:", document.cookie); 
      
  }).catch(error => {
     errorMessage.textContent =  error;
     errorMessage.hidden = false;
     console.error("Fetch failed:", error);
  });
}