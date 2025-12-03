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
    } else {
        let newRow = table.insertRow(-1);

        let nameCell = newRow.insertCell(0);
        let valueCell = newRow.insertCell(1);

        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);

        newText = document.createTextNode(`${value}€`);
        valueCell.appendChild(newText);
         let combobox = document.getElementById("transactionTotalInputCombobox");
        const newOption = document.createElement('option');
         newOption.text = name;
          combobox.appendChild(newOption);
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

        let correctDate = convertDate(date);
        let newText = document.createTextNode(`${correctDate}`);
        dateCell.appendChild(newText);

        newText = document.createTextNode(`${value}€`);
        valueCell.appendChild(newText);

        newText = document.createTextNode(`${type}`);
        typeCell.appendChild(newText);

        if(!expense.checked)
            newText = document.createTextNode(`despesa`);
        else
            newText = document.createTextNode(`receita`);
        expenseCell.appendChild(newText);
        newText = document.createTextNode(`${total}`)
        totalCell.appendChild(newText);
        addToTotal(value, total);
    }

}


function addType() {
     let table = document.getElementById("transactionTypeTable");

    let name = document.getElementById("tiposNameInput").value;


    if (valueExistsInTable(name, "transactionTypeTable")) {
        alert("Nome já existe")
    } else {
        let newRow = table.insertRow(-1);

        let nameCell = newRow.insertCell(0);

        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);
                let combobox = document.getElementById("transactionTypeInputCombobox");
        const newOption = document.createElement('option');
  newOption.text = name;

  // Add it to the select
  combobox.appendChild(newOption);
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

function convertDate(date){
    let days = date.split('-')[2];
    let month = date.split('-')[1];
    let year = date.split('-')[0];
    return `${days}/${month}/${year}`;
}

function addToTotal(value, total){
     let table = document.getElementById("totaisTable");
    for (let i = 1; i < table.rows.length; i++) {
        let row = table.rows[i];
        for (let j = 0; j < row.cells.length; j++) {
            if (row.cells[j].textContent === total) {
                let newTotal =  Number(row.cells[j+1].textContent.replaceAll('€','')) + + Number(value);
                row.cells[j+1].textContent = `${newTotal}€`;
                break;
            }
        }
    }

}