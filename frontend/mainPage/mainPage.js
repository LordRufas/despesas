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


function checkTransactions() {
    window.location.href = "../resumePage/resumePage.html";
}

function addTotal() {
    let table = document.getElementById("totaisTable");

    let name = document.getElementById("totaisNameInput").value;
    let value = document.getElementById("totaisValueInput").value;


    if (valueExistsInTable(name, "totaisTable")) {
        alert("Nome já existe")
    }  else if (name === "" || value === "") {
        alert("Os campos têm que estar preenchidos já existe")
    }else {
        let newRow = table.insertRow(-1);

        let nameCell = newRow.insertCell(0);
        let valueCell = newRow.insertCell(1);
        
        let delCell = newRow.insertCell(2);
        delCell.appendChild(document.createTextNode(`d`));

        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);

        newText = document.createTextNode(`${value}€`);
        valueCell.appendChild(newText);
        let combobox = document.getElementById("transactionTotalInputCombobox");
        const newOption = document.createElement('option');
        newOption.text = name;
        combobox.appendChild(newOption);
        sortTable(0,"totaisTable", 1);
    }

}

function addTransaction() {

    let table = document.getElementById("transacaoTable");

    let date = document.getElementById("transactionTypeInputDate").value;
    let value = document.getElementById("transactionTypeInputValue").value;
    let type = document.getElementById("transactionTypeInputCombobox").value;
    let expense = document.getElementById("transactionTypeInputCheckbox");
    let total = document.getElementById("transactionTotalInputCombobox").value;

    if (date === "" || value === "") {
        alert("Os campos têm que estar preenchidos já existe")
    } else {
        let newRow = table.insertRow(-1);

        let dateCell = newRow.insertCell(0);
        let valueCell = newRow.insertCell(1);
        let typeCell = newRow.insertCell(2);
        let expenseCell = newRow.insertCell(3);
        let totalCell = newRow.insertCell(4);
        let delCell = newRow.insertCell(5);
        delCell.appendChild(document.createTextNode(`d`));

        let correctDate = convertDate(date);
        let newText = document.createTextNode(`${correctDate}`);
        dateCell.appendChild(newText);

        newText = document.createTextNode(`${value}€`);
        valueCell.appendChild(newText);

        newText = document.createTextNode(`${type}`);
        typeCell.appendChild(newText);

        if (!expense.checked)
            newText = document.createTextNode(`despesa`);
        else
            newText = document.createTextNode(`receita`);
        expenseCell.appendChild(newText);
        newText = document.createTextNode(`${total}`)
        totalCell.appendChild(newText);
        addToTotal(value, total);
        sortTable(0,"transacaoTable", -1);
    }

}


function addType() {
    let table = document.getElementById("transactionTypeTable");

    let name = document.getElementById("tiposNameInput").value;


    if (valueExistsInTable(name, "transactionTypeTable")) {
        alert("Nome já existe")
    } else if (name === "") {
        alert("Os campos têm que estar preenchidos já existe")
    }else {
        let newRow = table.insertRow(-1);

        let nameCell = newRow.insertCell(0);
        
        let delCell = newRow.insertCell(1);
        delCell.appendChild(document.createTextNode(`d`));

        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);
        let combobox = document.getElementById("transactionTypeInputCombobox");
        const newOption = document.createElement('option');
        newOption.text = name;

        // Add it to the select
        combobox.appendChild(newOption);
        sortTable( 0,"transactionTypeTable", 1);
    }

}



function valueExistsInTable(value, tableName) {
    let table = document.getElementById(`${tableName}`);
    for (let i = 1; i < table.rows.length; i++) {
        let row = table.rows[i];
        for (let j = 0; j < row.cells.length; j++) {
            if (row.cells[j].textContent === value) {
                return true;
            }
        }
    }
}

function convertDate(date) {
    let days = date.split('-')[2];
    let month = date.split('-')[1];
    let year = date.split('-')[0];
    return `${days}/${month}/${year}`;
}

function addToTotal(value, total) {
    let table = document.getElementById("totaisTable");
    for (let i = 1; i < table.rows.length; i++) {
        let row = table.rows[i];
        for (let j = 0; j < row.cells.length; j++) {
            if (row.cells[j].textContent === total) {
                let newTotal = Number(row.cells[j + 1].textContent.replaceAll('€', '')) + +Number(value);
                row.cells[j + 1].textContent = `${newTotal}€`;
                break;
            }
        }
    }

}

let sortDirection = {};

function sortTable(columnIndex, tableName, direction) {

    const table = document.getElementById(tableName);
    const tbody = table.querySelector("tbody");
    const rows = Array.from(tbody.querySelectorAll("tr"));

    // Toggle direction per column
    sortDirection[columnIndex] = !sortDirection[columnIndex];

    let multiplier = sortDirection[columnIndex] ? 1 : -1;

     if(direction !== undefined)
        multiplier = direction;

    const sortedRows = rows.sort((a, b) => {
        const A = a.children[columnIndex].innerText.trim().replaceAll('€', '').replaceAll(",", ".");
        const B = b.children[columnIndex].innerText.trim().replaceAll('€', '').replaceAll(",", ".");

        // numeric comparison if both are numbers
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

        // string comparison
        return A.localeCompare(B) * multiplier;
    });

    // Add rows back into the table in new order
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

function confirmDel(id){
    document.getElementById('confirmButton').hidden = false;
    document.getElementById('delButton').hidden = true;
}

function delRow(id){
    document.getElementById('confirmButton').hidden = true;
    document.getElementById('delButton').hidden = false;
}