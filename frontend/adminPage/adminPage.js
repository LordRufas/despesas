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
    for (const item of data) {

        let name = item.nome;
        let value = item.valor;
        let newRow = table.insertRow(-1);

        let nameCell = newRow.insertCell(0);
        let valueCell = newRow.insertCell(1);

        let changeCell = newRow.insertCell(2);
        let btn = document.createElement("button");

        btn.onclick = function() {
            changeData(btn);
        };

        btn.className = "editButton";
        changeCell.appendChild(btn);
        btn.textContent = "Editar";
        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);

        newText = document.createTextNode(`${value}€`);
        valueCell.appendChild(newText);

        const newOption = document.createElement('option');
        newOption.text = name;


    }
    sortTable(0, "totaisTable", 1);

}

function addUserType(data) {
    let table = document.getElementById("transactionTypeTable");
    for (const item of data) {

        let name = item.nome;
        let newRow = table.insertRow(-1);

        let nameCell = newRow.insertCell(0);

        let changeCell = newRow.insertCell(1);
        let btn = document.createElement("button");

        btn.onclick = function() {
            changeData(btn);
        };

        btn.className = "editButton";
        changeCell.appendChild(btn);
        btn.textContent = "Editar";

        let newText = document.createTextNode(`${name}`);
        nameCell.appendChild(newText);

        const newOption = document.createElement('option');
        newOption.text = name;



    }
    sortTable(0, "transactionTypeTable", 1);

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

function checkTransactions() {
    window.location.href = "../resumePage/resumePage.html";
}

function goToMainPage() {
    window.location.href = "../mainPage/mainPage.html";
}

function deleteCookie(name) {
    document.cookie = name + "=; path=/; max-age=0";
}

function doReturn() {
    window.location.href = "../mainPage/mainPage.html";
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


function addToMap(key, value, map) {
    if (map.has(key)) {
        map.set(key, map.get(key) + value); // sum values
    } else {
        map.set(key, value); // create new entry
    }
}

function changeData(button) {
    let row = button.closest("tr");
    let table = button.closest("table");
    let index = -1;
    switch (table.id) {
        case 'totaisTable':
            changeTotais(row);
            break;
        case 'transactionTypeTable':
            changeTransactionType(row);
            break;
    }
}

function changeTransactionType(row) {
    let div = document.getElementById("changeTypeDiv");
    div.hidden = false;
    let textbox = document.getElementById("typeTextBox");
    textbox.placeholder = row.cells[0].textContent;

}

function changeTotais(row) {
    let div = document.getElementById("changeTotaisDiv");
    div.hidden = false;
    let textbox = document.getElementById("totalTextBox");
    textbox.placeholder = row.cells[0].textContent;
    let numberBox = document.getElementById("totalNumberBox");
    numberBox.placeholder = row.cells[1].textContent;
}

function changeRow(button) {
    let id = button.id;
    if (id === 'totalButton') {
        let oldText = document.getElementById("totalTextBox").placeholder;
        let oldNumber = document.getElementById("totalNumberBox").placeholder;
        let newText = document.getElementById("totalTextBox").value;
        let newNumber = document.getElementById("totalNumberBox").value;

        if (newText === '' && newNumber === '')
            alert("Os campos têm que estar preenchidos");
        else if (oldText === newText && newNumber === oldNumber) {
            alert("Os dados são iguais");
        } else if(oldText !== newText && valueExistsInTable(newText, 'totaisTable') ){
            alert("O nome já existe");
        }else {
            if (oldText === newText && newNumber !== oldNumber) {
                if(newNumber === "")
                    newNumber = oldNumber;
                fetch('http://localhost:8080/totais/changeValorTotal', {
                    method: 'POST',
                    credentials: 'include',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        "username": getCookie("username"),
                        "oldNome": oldText,
                        "valor": newNumber.replace('€','')
                    })

                }).then(response => {
                    return response.json();

                }).then(data => {
                    if (data.statusCode !== 200) {
                        alert("Ocorreu um erro: " + data.statusMessage);
                    } else {

                        updateTotaisTable(oldText, newText, newNumber);
                    }
                }).catch(error => {
                    console.error("Fetch failed:", error);
                    alert("Ocorreu um erro: " + error);
                });

            } else if (oldText !== newText && newNumber.replace('€','') === oldNumber.replace('€','')) {
                if(newText === "")
                    newText = oldText;
                if(newText === "")
                    newText = oldText;
                fetch('http://localhost:8080/totais/updateNomeTotal', {
                    method: 'POST',
                    credentials: 'include',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        "username": getCookie("username"),
                        "oldNome": oldText,
                        "newNome": newText,
                        "valor": oldNumber.replace('€','')
                    })

                }).then(response => {
                    return response.json();

                }).then(data => {
                    if (data.statusCode !== 200) {
                        alert("Ocorreu um erro: " + data.statusMessage);
                    } else {

                        updateTotaisTable(oldText, newText, newNumber);
                    }
                }).catch(error => {
                    console.error("Fetch failed:", error);
                    alert("Ocorreu um erro: " + error);
                });

            } else if (oldText !== newText && newNumber !== oldNumber) {
                 if(newText === "")
                    newText = oldText;
                fetch('http://localhost:8080/totais/updateNomeTotal', {
                    method: 'POST',
                    credentials: 'include',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        "username": getCookie("username"),
                        "oldNome": oldText,
                        "newNome": newText,
                        "valor": oldNumber.replace('€','')
                    })

                }).then(response => {
                    return response.json();

                }).then(data => {
                    if (data.statusCode !== 200) {
                        alert("Ocorreu um erro: " + data.statusMessage);
                    } else {
                         if(newNumber === "")
                            newNumber = oldNumber;
                        fetch('http://localhost:8080/totais/changeValorTotal', {
                            method: 'POST',
                            credentials: 'include',
                            headers: {
                                'Content-Type': 'application/json'
                            },
                            body: JSON.stringify({
                                "username": getCookie("username"),
                                "oldNome": newText,
                                "valor": newNumber.replace('€','')
                            })

                        }).then(response => {
                            return response.json();

                        }).then(data => {
                            if (data.statusCode !== 200) {
                                alert("Ocorreu um erro: " + data.statusMessage);
                            } else {

                                updateTotaisTable(oldText, newText, newNumber);
                            }
                        }).catch(error => {
                            console.error("Fetch failed:", error);
                            alert("Ocorreu um erro: " + error);
                        });
                    }
                }).catch(error => {
                    console.error("Fetch failed:", error);
                    alert("Ocorreu um erro: " + error);
                });
            }

        }
    } else {
        let oldText = document.getElementById("typeTextBox").placeholder;
        let newText = document.getElementById("typeTextBox").value;
        if (newText === '')
            alert("Os campos têm que estar preenchidos");
        else if (valueExistsInTable(newText, 'transactionTypeTable')) {
            alert("O nome já existe");
        } else {
            fetch('http://localhost:8080/tipo/update', {
                method: 'POST',
                credentials: 'include',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({
                    "username": getCookie("username"),
                    "oldName": oldText,
                    "newName": newText
                })

            }).then(response => {
                return response.json();

            }).then(data => {
                if (data.statusCode !== 200) {
                    alert("Ocorreu um erro: " + data.statusMessage);
                } else {
                    let row = getRow(oldText, 'transactionTypeTable')
                    row.cells[0].textContent = newText;
                    let div = document.getElementById("changeTypeDiv");
                    div.hidden = true;
                    let textbox = document.getElementById("typeTextBox");
                    textbox.placeholder = '';
                    textbox.value = '';

                }
            }).catch(error => {
                console.error("Fetch failed:", error);
                alert("Ocorreu um erro: " + error);
            });

        }
    }



}

function updateTotaisTable(oldText, newText, newNumber) {

    let row = getRow(oldText, 'totaisTable')
    row.cells[0].textContent = newText;
    row.cells[1].textContent = Number(newNumber.replace('€','')).toFixed(2) + '€';

    let div = document.getElementById("changeTotaisDiv");
    div.hidden = true;
    let textbox = document.getElementById("totalTextBox");
    textbox.placeholder = '';
    textbox.value = '';
    let numberBox = document.getElementById("totalNumberBox");
    numberBox.placeholder = '';
    numberBox.value = ''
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

function getRow(name, tableName) {
    let table = document.getElementById(`${tableName}`);
    for (let i = 1; i < table.rows.length; i++) {
        let row = table.rows[i];
        if (row.cells[0].textContent === name) {
            return row;
        }

    }
}

function delRowOnTable(rowIndex, tableName) {
    let table = document.getElementById(tableName);
    table.deleteRow(rowIndex);
    //sortTable(0, table.id);
}