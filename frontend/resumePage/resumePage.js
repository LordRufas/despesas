window.onload=function(){
    getInitialData();
}

function getInitialData(){
    const p = document.getElementById("welcomeUsername");
   
    const username = getCookie("username");
     p.textContent = `Bem vind@ ${username}`;

}


function getCookie(name) {
    const cookies = document.cookie.split("; ");
    for (let cookie of cookies) {
        const [key, value] = cookie.split("=");
        if (key === name) {
            return decodeURIComponent(value);
        }
    }
    return null; 
}

function doLogout(){
    const cookies = document.cookie.split("; ");
    for (let cookie of cookies) {
        const [key, value] = cookie.split("=");
        deleteCookie(key);

    }

    window.location.href = "../loginPage/loginPage.html";

}

function deleteCookie(name) {
    document.cookie = name + "=; path=/; max-age=0";
}

function doReturn(){
 window.location.href = "../mainPage/mainPage.html";
}

function searchTransactions(){
console.log("searchtransactions");
}