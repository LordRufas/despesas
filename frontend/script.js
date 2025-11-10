async function doLogin() {

    const username = document.getElementById("username").value;
    const password = document.getElementById("pass").value;

    fetch(`http://localhost:8080/doLogin?
      username=${username}&password=${password}`).then(response => {
    if (!response.ok) {
      // response.ok is false if status is 4xx or 5xx
      throw new Error(`HTTP error! Status: ${response.status}`);
    }
    return response.json(); // parse the body as JSON
  })
  .then(data => {
    console.log("Data received:", data);
       console.log("Data received2:", data.statusCode);
    console.log("Data received1:", data.message);
  })
  .catch(error => {
    console.error("Fetch failed:", error);
  });


      /*
      .then(data =>{
         const errorMessage = document.getElementById("LoginWarningMessage")
      errorMessage.textContent = data.json().message;
      errorMessage.hidden = false;
      }
        
      )
      .catch(error =>{
       /*  const errorMessage = document.getElementById("LoginWarningMessage")
      errorMessage.textContent = error;
      errorMessage.hidden = false;
       console.error("Fetch failed:", error);
      })*/
  
  /*  const response = await fetch(`http://localhost:8080/doLogin?
      username=${username}&password=${password}`);
    if (!response.ok) {
      const data = await response.json();
      const errorMessage = document.getElementById("LoginWarningMessage")
      errorMessage.textContent = response.message;
      errorMessage.hidden = false;
      throw new Error("Network error");
    }
    else{
      const data = await response.json();
      
      if(data.statusCode!== "200"){
        const data = await response.json();
        const errorMessage = document.getElementById("LoginWarningMessage")
        errorMessage.textContent = response.message;
        errorMessage.hidden = false;


      }
      else{

        window.location.replace("https://example.com");
      }
    }

    const data = await response.json();
    console.log("Data received:", data);
  } catch (error) {
    console.error("Error:", error);
  }*/
}