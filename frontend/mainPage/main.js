window.onload=function(){
    getInitialData();
}

function getInitialData(){
    const sessionToken = getCookie("sessionToken");
     const p = document.getElementById("toDel");
    if(sessionToken === undefined || sessionToken === null){
         forceLogout();
    }else{
   
    const username = getCookie("username");
     p.textContent = `${username}`;
    }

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

function forceLogout(){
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