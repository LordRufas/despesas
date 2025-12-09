window.addEventListener("pageshow", () => {
    const navType = performance.getEntriesByType("navigation")[0].type;

    if (navType === "reload") {
        // User refreshed the page
        sessionStorage.clear();

    }
});

window.onload = function() {
    getInitialData();
}


function getInitialData() {
    const userCreated = sessionStorage.getItem("userCreated");
    const successMessage = document.getElementById("LoginSuccessMessage");
    if (userCreated === "true") {
        successMessage.hidden = false;
    } else
        successMessage.hidden = true;
}



async function doLogin() {

    const username = document.getElementById("username").value;
    const password = document.getElementById("pass").value;
    const warningMessage = document.getElementById("LoginWarningMessage");
    const errorMessage = document.getElementById("LoginErrorMessage");
    const successMessage = document.getElementById("LoginSuccessMessage");
    //To avoid duplicaded messages
    warningMessage.hidden = true;
    errorMessage.hidden = true;
    successMessage.hidden = true;

    if (username == "" || password == "") {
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
        body: JSON.stringify({
            username,
            password
        })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200) {
            warningMessage.textContent = data.statusMessage;
            warningMessage.hidden = false;
        } else {
            document.cookie = `username=${username};path=/; max-age=86400; SameSite=Lax`;
            window.location.href = "../mainPage/mainPage.html"
        }
    }).catch(error => {
        errorMessage.textContent = error;
        errorMessage.hidden = false;
        console.error("Fetch failed:", error);
    });
}


async function doGotToCreationPage() {
    window.location.href = "../createUserPage/CreateUserPage.html";
}