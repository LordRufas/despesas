window.onload = function() {
    getInitialData();
}

function getInitialData() {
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

function doLogout() {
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

function doReturn() {
    window.location.href = "../mainPage/mainPage.html";
}

function searchTransactions() {
 fetch('http://localhost:8080/transacao/byUserAndDate', {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            "username": getCookie("username"),
        "month":11,
        "year":2025
    })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200 ) {
           alert("Ocorreu um erro: ", data.statusMessage);
        } else { 
		return data;

        }
    }).catch(error => {
        console.error("Fetch failed:", error);
        alert("Ocoreu um erro: ", error);
    });
}


function searchDespesas() {
    
}


function searchReceitas() {
     fetch('http://localhost:8080/transacao/byUser', {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            "username": getCookie("username"),
        "receita":true
        })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200) {
           alert("Ocorreu um erro: ", data.statusMessage);
        } else { 
		
            return data;
        }
    }).catch(error => {
        console.error("Fetch failed:", error);
        alert("Ocoreu um erro: ", error);
    });
}



let sortDirection = {};

function sortTable(columnIndex, tableName, direction) {

    const table = document.getElementById(tableName);
    const tbody = table.querySelector("tbody");
    const rows = Array.from(tbody.querySelectorAll("tr"));

    sortDirection[columnIndex] = !sortDirection[columnIndex];

    let multiplier = sortDirection[columnIndex] ? 1 : -1;

    if (direction !== undefined)
        multiplier = 1;

    const sortedRows = rows.sort((a, b) => {
        const A = a.children[columnIndex].innerText.trim().replaceAll('€', '').replaceAll(",", ".");
        const B = b.children[columnIndex].innerText.trim().replaceAll('€', '').replaceAll(",", ".");

        if (isNumber(A) && isNumber(B)) {
            return (Number(A) - Number(B)) * multiplier;
        }
        if (isDateDMY(A) && isDateDMY(B)) {
            const d1 = dateFromDMY(A);
            const d2 = dateFromDMY(B);

            if (d1 > d2)
                return 1 * multiplier;
            if (d1 < d2)
                return -1 * multiplier;
            return 0;
        }

        return A.localeCompare(B) * multiplier;
    });

    sortedRows.forEach(row => tbody.appendChild(row));
}

function isNumber(number) {
    return !isNaN(Number(number));
}



function isDateDMY(str) {
    const regex = /^\d{2}\/\d{2}\/\d{4}$/;
    if (!regex.test(str)) return false;

    const [d, m, y] = str.split("/").map(Number);
    const date = new Date(y, m - 1, d);

    return (
        date.getFullYear() === y &&
        date.getMonth() === m - 1 &&
        date.getDate() === d
    );
}

function dateFromDMY(str) {
    const [d, m, y] = str.split("/").map(Number);
    return new Date(y, m - 1, d);
}