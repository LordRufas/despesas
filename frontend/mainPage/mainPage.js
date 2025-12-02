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


function checkTransactions(){
      window.location.href = "../resumePage/resumePage.html";
}

function addTotal(){
    console.log("addTotal");
}
function addTransaction(){
  console.log("addTransaction");

}
function saveChanges(){
    console.log("saveChanges");

}
function addType(){
    console.log("addType");

}