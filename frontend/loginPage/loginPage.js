async function doLogin() {

    const username = document.getElementById("username").value;
    const password = document.getElementById("pass").value;
    const warningMessage = document.getElementById("LoginWarningMessage");
    const errorMessage = document.getElementById("LoginErrorMessage");
    //To avoid duplicaded messages
    warningMessage.hidden = true;
    errorMessage.hidden = true;

    
    if(username == "" || password == ""){
      warningMessage.hidden = false;
      warningMessage.textContent = "campos invalidos";
      return;
    }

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
     if(data.statusCode!== 200){
        warningMessage.textContent = data.statusMessage;
        warningMessage.hidden = false;
      }
      else{
        document.cookie = `username=${username};path=/; max-age=86400; SameSite=Lax`;
        document.cookie = `sessionToken=${data.sessionToken};path=/; max-age=86400; SameSite=Lax`;
        window.location.href = "../mainPage/main.html";
      }
  }).catch(error => {
     errorMessage.textContent =  error;
     errorMessage.hidden = false;
     console.error("Fetch failed:", error);
  });
}