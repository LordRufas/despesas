window.onload = function() {
    getInitialData();
}

function getInitialData() {
    const p = document.getElementById("welcomeUsername");

    const username = sessionStorage.getItem("username");
    p.textContent = `Bem vind@ ${username}`;

}


function getCookie(name) {
    
    return sessionStorage.getItem("username");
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

function goToAdminPage() {
    window.location.href = "../adminPage/adminPage.html";
}

function searchTransactions() {
    deleteFromTable("typeTable");
    deleteFromTable("despesasTable");
    deleteFromTable("receitasTable");
    let warning = document.getElementById("warningMessage");
    warning.hidden = true;
    let date = document.getElementById("transacaoCalendario").value.split("-");
    let year = date[0];
    let month = date[1];
    fetch('http://localhost:8080/transacao/byUserAndDate', {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            "username": getCookie("username"),
            "month": Number(month),
            "year": Number(year)
        })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200) {
            alert("Ocorreu um erro: ", data.statusMessage);
        } else if(data.transacoes.length === 0){
            warning.hidden = false;
        }else{
            addDataToTable(data);
        }
    }).catch(error => {
        console.error("Fetch failed:", error);
        alert("Ocorreu um erro: " + error);
    });
}


function addDataToTable(data) {
    let table = document.getElementById("typeTable");
    let receitas = new Map();
    let despesas = new Map();
    for (const item of data.transacoes) {

        let newRow = table.insertRow(-1);
        let name = item.nome;
        let value = item.valor;
        let date = item.data;
        let total = item.total;
        let receita = item.receita;

        let dateCell = newRow.insertCell(0);
        let valueCell = newRow.insertCell(1);
        let nameCell = newRow.insertCell(2);
        let totalCell = newRow.insertCell(3);


        let receitaCell = newRow.insertCell(4);

        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);

        newText = document.createTextNode(`${value}€`);
        valueCell.appendChild(newText);

        newText = document.createTextNode(`${date}`);
        dateCell.appendChild(newText);

        newText = document.createTextNode(`${total}`);
        totalCell.appendChild(newText);

        if (receita === true){
            newText = document.createTextNode("receita");
            addToMap(name, value, receitas);
        }
        else{
            newText = document.createTextNode("despesa");
            addToMap(name, value, despesas);
        }
        receitaCell.appendChild(newText);


    }
    table = document.getElementById("despesasTable");
    for (const item of despesas) {

        let newRow = table.insertRow(-1);
        let name = item[0];
        let value = item[1];
        let nameCell = newRow.insertCell(0);
        let valueCell = newRow.insertCell(1);

        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);

        newText = document.createTextNode(`${value}€`);
        valueCell.appendChild(newText);


    }
     table = document.getElementById("receitasTable");
    for (const item of receitas) {

        let newRow = table.insertRow(-1);
        let name = item[0];
        let value = item[1];
        let nameCell = newRow.insertCell(0);
        let valueCell = newRow.insertCell(1);

        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);

        newText = document.createTextNode(`${value}€`);
        valueCell.appendChild(newText);


    }
    sortTable(0, "typeTable", -1);
    sortTable(1, "despesasTable", -1);
    sortTable(1, "receitasTable", -1);


}



let sortDirection = {};

function sortTable(columnIndex, tableName, direction) {

    const table = document.getElementById(tableName);
    const tbody = table.querySelector("tbody");
    let rows = [];
    for (let i = 1; i < table.rows.length; i++)
        rows.push(table.rows[i]);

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

function deleteFromTable(table) {
    let t = document.getElementById(table);
    let i = t.rows.length;
    while (t.rows.length > 1) {
        i--;
        t.deleteRow(i);
    }
}


function addToMap(key, value, map) {
    if (map.has(key)) {
        map.set(key, map.get(key) + value); // sum values
    } else {
        map.set(key, value); // create new entry
    }
}