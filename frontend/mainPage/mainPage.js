window.onload = function() {
    getInitialData();
}

function getInitialData() {
    const p = document.getElementById("welcomeUsername");

    const username = sessionStorage.getItem("username");
    p.textContent = `Bem vind@ ${username}`;

    getTotaisByUser(username);
    getTypesByUser(username);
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


function checkTransactions() {
    window.location.href = "../resumePage/resumePage.html";
}

function goToAdminPage() {
    window.location.href = "../adminPage/adminPage.html";
}

function getTypesByUser(username) {
    fetch('http://localhost:8080/tipo/get', {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            username
        })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200) {
            console.log("NOK");
        } else {
            addUserType(data.tipo);
        }
    }).catch(error => {
        console.error("Fetch failed:", error);
        alert("Ocorreu um erro: " + error);
    });

}

function getTotaisByUser(username) {
    fetch('http://localhost:8080/totais/byUser', {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            username
        })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200) {
            console.log("NOK");
        } else {
            addUserTotal(data.userTotais);
        }
    }).catch(error => {
        console.error("Fetch failed:", error);
        alert("Ocorreu um erro: " + error);
    });
}


function addUserTotal(data) {
    let table = document.getElementById("totaisTable");
    let combobox = document.getElementById("transactionTotalInputCombobox");
    for (const item of data) {

        let name = item.nome;
        let value = item.valor;
        let newRow = table.insertRow(-1);

        let nameCell = newRow.insertCell(0);
        let valueCell = newRow.insertCell(1);

        let delCell = newRow.insertCell(2);

        let btn = document.createElement("button");

        btn.onclick = function() {
            confirmDel(btn);
        };

        btn.className = "delButton";
        delCell.appendChild(btn);
        btn.textContent = "X";

        btn = document.createElement("button");

        btn.className = "confirmButton";
        btn.textContent = "V";

        btn.onclick = function() {
            delRow(btn);
        };
        btn.hidden = true;
        delCell.appendChild(btn);
        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);

        newText = document.createTextNode(`${value}€`);
        valueCell.appendChild(newText);

        const newOption = document.createElement('option');
        newOption.text = name;
        combobox.appendChild(newOption);


    }
    sortTable(0, "totaisTable", 1);

    sortComboBox(combobox);
}

function addUserType(data) {
    let table = document.getElementById("transactionTypeTable");
    let combobox = document.getElementById("transactionTypeInputCombobox");
    for (const item of data) {

        let name = item.nome;
        let newRow = table.insertRow(-1);

        let nameCell = newRow.insertCell(0);

        let delCell = newRow.insertCell(1);
        let btn = document.createElement("button");

        btn.onclick = function() {
            confirmDel(btn);
        };

        btn.className = "delButton";
        delCell.appendChild(btn);
        btn.textContent = "X";

        btn = document.createElement("button");

        btn.className = "confirmButton";
        btn.textContent = "V";

        btn.onclick = function() {
            delRow(btn);
        };
        btn.hidden = true;
        delCell.appendChild(btn);

        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);

        const newOption = document.createElement('option');
        newOption.text = name;
        combobox.appendChild(newOption);


    }
    sortTable(0, "transactionTypeTable", 1);

    sortComboBox(combobox);
}

function addTotal() {

    let table = document.getElementById("totaisTable");

    let name = document.getElementById("totaisNameInput").value;
    let value = document.getElementById("totaisValueInput").value;


    if (valueExistsInTable(name, "totaisTable")) {
        alert("Nome já existe")
    } else if (name === "" || value === "") {
        alert("Os campos têm que estar preenchidos");
    } else {

        fetch('http://localhost:8080/totais/addTotais', {
            method: 'POST',
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                "username": getCookie("username"),
                "nome": name,
                "valor": value
            })

        }).then(response => {
            return response.json();

        }).then(data => {
            if (data.statusCode !== 200 || data.statusMessage !== "Total adicionado com sucesso") {
                alert("Ocorreu um erro: " + data.statusMessage);
            } else {
                document.getElementById("totaisNameInput").value = null;
                document.getElementById("totaisValueInput").value = null
                addTotalOnTable(table, name, value);
                

            }
        }).catch(error => {
            console.error("Fetch failed:", error);
            alert("Ocorreu um erro: " + error);
        });
    }

}

function addTotalOnTable(table, name, value) {
    let newRow = table.insertRow(-1);

    let nameCell = newRow.insertCell(0);
    let valueCell = newRow.insertCell(1);

    let delCell = newRow.insertCell(2);
    let btn = document.createElement("button");

    btn.onclick = function() {
        confirmDel(btn);
    };

    btn.className = "delButton";
    delCell.appendChild(btn);
    btn.textContent = "X";

    btn = document.createElement("button");

    btn.className = "confirmButton";
    btn.textContent = "V";

    btn.onclick = function() {
        delRow(btn);
    };
    btn.hidden = true;
    delCell.appendChild(btn);

    let newText = document.createTextNode(`${name}`);
    nameCell.appendChild(newText);

    newText = document.createTextNode(`${Number(value).toFixed(2)}€`);
    valueCell.appendChild(newText);
    let combobox = document.getElementById("transactionTotalInputCombobox");
    const newOption = document.createElement('option');
    newOption.text = name;
    combobox.appendChild(newOption);
    sortTable(0, "totaisTable", 1);

    sortComboBox(combobox);

}

function addTransaction() {

    let table = document.getElementById("transacaoTable");

    let date = document.getElementById("transactionTypeInputDate").value;
    let value = document.getElementById("transactionTypeInputValue").value;
    let type = document.getElementById("transactionTypeInputCombobox").value;
    let expense = document.getElementById("transactionTypeInputCheckbox");
    let total = document.getElementById("transactionTotalInputCombobox").value;


    if (date === "" || value === "") {
        alert("Os campos têm que estar preenchidos")
    } else {
        fetch('http://localhost:8080/transacao/createTransacao', {
            method: 'POST',
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                "username": getCookie("username"),
                "date": date + " 00:00:00",
                "value": value,
                "receita": expense.checked,
                "total": total,
                "nome": type
            })

        }).then(response => {
            return response.json();

        }).then(data => {
            if (data.statusCode !== 200) {
                alert("Ocorreu um erro: " + data.statusMessage);
            } else {
                if (expense.checked)
                    addToTotal(value, total);
                else
                    updateTotaisValue(total, value);

                addTransactionOnTable(table, date, value, type, expense, total);
                document.getElementById("transactionTypeInputValue").value = null;

            }
        }).catch(error => {
            console.error("Fetch failed:", error);
            alert("Ocorreu um erro: " + error);
        });


    }
}

function addTransactionOnTable(table, date, value, type, expense, total) {

    let newRow = table.insertRow(-1);

    let dateCell = newRow.insertCell(0);
    let valueCell = newRow.insertCell(1);
    let typeCell = newRow.insertCell(2);
    let expenseCell = newRow.insertCell(3);
    let totalCell = newRow.insertCell(4);
    let delCell = newRow.insertCell(5);
    let btn = document.createElement("button");

    btn.onclick = function() {
        confirmDel(btn);
    };

    btn.className = "delButton";
    btn.textContent = "X";
    delCell.appendChild(btn);

    btn = document.createElement("button");

    btn.className = "confirmButton";
    btn.textContent = "V";

    btn.onclick = function() {
        delRow(btn);
    };
    btn.hidden = true;
    delCell.appendChild(btn);

    let correctDate = convertDate(date);
    let newText = document.createTextNode(`${correctDate}`);
    dateCell.appendChild(newText);

    newText = document.createTextNode(`${Number(value).toFixed(2)}€`);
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


    let dateInput = document.getElementById("transactionTypeInputDate");


    dateInput.value = `${date.split('-')[0]}-${date.split('-')[1]}-${date.split('-')[2]}`; //yyyy-mm-dd


    sortTable(0, "transacaoTable", -1);

}

function addType() {


    let table = document.getElementById("transactionTypeTable");

    let name = document.getElementById("tiposNameInput").value;


    if (valueExistsInTable(name, "transactionTypeTable")) {
        alert("Nome já existe")
    } else if (name === "") {
        alert("Os campos têm que estar preenchidos")
    } else {

        fetch('http://localhost:8080/tipo/add', {
            method: 'POST',
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                "username": getCookie("username"),
                "nome": name
            })

        }).then(response => {
            return response.json();

        }).then(data => {
            if (data.statusCode !== 200 || data.statusMessage !== "Tipo adicionado com sucesso") {
                alert("Ocorreu um erro: " + data.statusMessage);
            } else {
                addTypeOnTable(table, name);
                document.getElementById("tiposNameInput").value = null;
            }
        }).catch(error => {
            console.error("Fetch failed:", error);
            alert("Ocorreu um erro: " + error);
        });

    }
}


function addTypeOnTable(table, name) {

    let newRow = table.insertRow(-1);

    let nameCell = newRow.insertCell(0);

    let delCell = newRow.insertCell(1);
    let btn = document.createElement("button");

    btn.onclick = function() {
        confirmDel(btn);
    };

    btn.className = "delButton";
    btn.textContent = "X";
    delCell.appendChild(btn);

    btn = document.createElement("button");

    btn.className = "confirmButton";
    btn.textContent = "V";

    btn.onclick = function() {
        delRow(btn);
    };
    btn.hidden = true;
    delCell.appendChild(btn);
    let newText = document.createTextNode(`${name}`);
    nameCell.appendChild(newText);
    let combobox = document.getElementById("transactionTypeInputCombobox");
    const newOption = document.createElement('option');
    newOption.text = name;


    combobox.appendChild(newOption);
    sortTable(0, "transactionTypeTable", 1);
    sortComboBox(combobox);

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

    fetch('http://localhost:8080/totais/updateValorTotal', {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            "username": getCookie("username"),
            "oldNome": total,
            "valor": value
        })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200) {
            console.log("NOK");
        } else {
            addToTotalOnTable(value, total)

        }
    }).catch(error => {
        console.error("Fetch failed:", error);
        alert("Ocorreu um erro: " + error);
    });

}

function addToTotalOnTable(value, total) {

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
let hardDirection = 1;

function sortTable(columnIndex, tableName, direction) {

    const table = document.getElementById(tableName);
    const tbody = table.querySelector("tbody");
    let rows = [];
    for (let i = 1; i < table.rows.length; i++)
        rows.push(table.rows[i]);

    sortDirection[columnIndex] = !sortDirection[columnIndex];

    let multiplier = sortDirection[columnIndex] ? 1 : -1;

    if (direction === undefined){
        multiplier = hardDirection;
        hardDirection = hardDirection * -1;
    }
    else
       multiplier = direction; 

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

function getCorrectDate(date) {
    let currectDate = date.split("/");
    return currectDate[2] + "-" + currectDate[1] + "-" + currectDate[0] + " 00:00:00";
}

function confirmDel(button) {
    let row = button.closest("tr");
    let table = button.closest("table");
    let index = -1;
    switch (table.id) {
        case 'totaisTable':
            index = 2;
            break;
        case 'transacaoTable':
            index = 5;
            break;
        case 'transactionTypeTable':
            index = 1;
            break;
    }
    row.cells[index].children[0].hidden = true;
    row.cells[index].children[1].hidden = false;
}

function delRow(button) {
    let table = button.closest("table");
    switch (table.id) {
        case 'totaisTable':
            deleteTotal(button);
            break;
        case 'transacaoTable':
            deleteTransaction(button);
            break;
        case 'transactionTypeTable':
            deleteType(button);
            break;
    }
}

function deleteTotal(button) {
    let row = button.closest("tr");

    fetch('http://localhost:8080/totais/deleteTotais', {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            "username": getCookie("username"),
            "name": row.cells[0].textContent
        })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200) {
            alert("Ocorreu um erro: " + data.statusMessage);
        } else {
            delRowOnTable(button);

        }
    }).catch(error => {
        console.error("Fetch failed:", error);
        alert("Ocorreu um erro: " + error);
    });


}

function deleteTransaction(button) {
    let row = button.closest("tr");
    fetch('http://localhost:8080/transacao/deleteTransacao', {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            "username": getCookie("username"),
            "name": row.cells[2].textContent,
            "data": getCorrectDate(row.cells[0].textContent),
            "valor": row.cells[1].textContent.replace('€', ''),
            "total": row.cells[4].textContent,
            "receita": row.cells[3].textContent === "receita",
            "id": -1

        })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200) {
            alert("Ocorreu um erro: " + data.statusMessage);
        } else {
            if(row.cells[3].textContent==="despesa")
                addToTotal( row.cells[1].textContent.replace('€', ''),row.cells[4].textContent)
            else
                updateTotaisValue(row.cells[4].textContent,row.cells[1].textContent.replace('€', ''));
        
            delRowOnTable(button);


        }
    }).catch(error => {
        console.error("Fetch failed:", error);
        alert("Ocorreu um erro: " + error);
    });


}

function deleteType(button) {
    let row = button.closest("tr");
    fetch('http://localhost:8080/tipo/delete', {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            "username": getCookie("username"),
            "nome": row.cells[0].textContent
        })

    }).then(response => {
        return response.json();

    }).then(data => {
        if (data.statusCode !== 200) {
            alert("Ocorreu um erro: " + data.statusMessage);
        } else {
            delRowOnTable(button);

        }
    }).catch(error => {
        console.error("Fetch failed:", error);
        alert("Ocorreu um erro: " + error);
    });


}


function delRowOnTable(button) {
    //TODO
    let row = button.closest("tr");
    let table = button.closest("table");
    table.deleteRow(row.rowIndex);
    if (table.id === 'totaisTable') {
        updateTotais();
        updateTotaisValue();
    } else
        updateType();
}


function updateTotais() {
    let table = document.getElementById('totaisTable');
    let combobox = document.getElementById("transactionTotalInputCombobox");


    for (let j = combobox.options.length; j >= 0; j--) {
        combobox.remove(j);
    }
    for (let i = 1; i < table.rows.length; i++) {
        const newOption = document.createElement('option');
        newOption.text = table.rows[i].cells[0].textContent;
        combobox.appendChild(newOption);
    }
    sortComboBox(combobox);

}

function updateType() {
    let table = document.getElementById('transactionTypeTable');
    let combobox = document.getElementById("transactionTypeInputCombobox");


    for (let j = combobox.options.length; j >= 0; j--) {
        combobox.remove(j);
    }
    for (let i = 1; i < table.rows.length; i++) {
        const newOption = document.createElement('option');
        newOption.text = table.rows[i].cells[0].textContent;
        combobox.appendChild(newOption);
    }
    sortComboBox(combobox);

}

function sortComboBox(combobox) {
    const options = Array.from(combobox.options);

    options.sort((a, b) => a.text.localeCompare(b.text));

    combobox.innerHTML = "";

    options.forEach(option => combobox.add(option));
}



function updateTotaisValue(total, value) {

    let table = document.getElementById("totaisTable");
    for (let i = 1; i < table.rows.length; i++) {
        let row = table.rows[i];
        for (let j = 0; j < row.cells.length; j++) {
            if (row.cells[j].textContent === total) {

                let newTotal = Number(row.cells[j + 1].textContent.replaceAll('€', '')) - Number(value).toFixed(2);
                fetch('http://localhost:8080/totais/subtractValorTotal', {
                    method: 'POST',
                    credentials: 'include',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        "username": getCookie("username"),
                        "oldNome": total,
                        "valor": newTotal
                    })

                }).then(response => {
                    return response.json();

                }).then(data => {
                    if (data.statusCode !== 200) {
                        console.log("NOK");
                    } else {

                    }
                }).catch(error => {
                    console.error("Fetch failed:", error);
                    alert("Ocorreu um erro: " +  error);
                });
                row.cells[j + 1].textContent = `${Number(newTotal).toFixed(2)}€`;
                break;
            }
        }
    }
}