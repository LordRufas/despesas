async function doCreateUser() {

    const username = document.getElementById("username").value;
    const password = document.getElementById("pass").value;
    const warningMessage = document.getElementById("LoginWarningMessage");
    const errorMessage = document.getElementById("LoginErrorMessage");
    //To avoid duplicaded messages
    warningMessage.hidden = true;
    errorMessage.hidden = true;


    if (username == "" || password == "") {
        warningMessage.hidden = false;
        warningMessage.textContent = "campos invalidos";
        return;
    }

    fetch('http://localhost:8080/createUser', {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            "username": username,
            "password": password
        })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200) {
            warningMessage.textContent = data.statusMessage;
            warningMessage.hidden = false;
        } else {
            sessionStorage.setItem("userCreated", true);
            window.location.href = "../loginPage/loginPage.html";
        }
    }).catch(error => {
        errorMessage.textContent = error;
        errorMessage.hidden = false;
        console.error("Fetch failed:" + error);
    });
}

async function doGoBack() {
    sessionStorage.setItem("userCreated", false);
    window.location.href = "../loginPage/loginPage.html";

}