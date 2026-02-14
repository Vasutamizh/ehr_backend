const baseUrl = "http://localhost:8080";
let currentUser = localStorage.getItem("user");


function registerUser() {
    const username = document.getElementById("username").value;
    const role = document.getElementById("role").value;

    fetch(`${baseUrl}/users/register?username=${username}&role=${role}`, {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {
        document.getElementById("result").innerText = "User Registered!";
    });
}

function login() {
    const username = document.getElementById("username").value;
    localStorage.setItem("user", username);
    window.location.href = "dashboard.html";
}

function showSection(id) {
    document.querySelectorAll(".section").forEach(sec => {
        sec.classList.add("hidden");
    });
    document.getElementById(id).classList.remove("hidden");
}

function addPatient() {
    const name = document.getElementById("patientName").value;

    fetch(`http://localhost:8080/api/patients?name=${name}`, {
        method: "POST"
    })
    .then(res => res.json())
    .then(() => {
        document.getElementById("patientMsg").innerText = "Patient Added!";
        loadPatients(); // reload dropdown
    });
}

function addRecord() {
    const patientId = document.getElementById("patientSelect").value;
    const data = document.getElementById("recordData").value;
    const username = localStorage.getItem("user");

    fetch(`http://localhost:8080/patients/add?patientId=${patientId}&data=${data}&username=${username}`, {
        method: "POST"
    })
    .then(res => res.json())
    .then(() => {
        document.getElementById("recordMsg").innerText = "Record Saved!";
    });
}


function viewRecord() {
    const id = document.getElementById("recordId").value;

    fetch(`${baseUrl}/patients/view/${id}?username=${currentUser}`)
    .then(res => res.text())
    .then(data => {
        document.getElementById("viewResult").innerText = data;
    });
}


function loadPatients() {
    fetch("http://localhost:8080/api/patients")
    .then(res => res.json())
    .then(data => {
        const select = document.getElementById("patientSelect");
        select.innerHTML = "";

        data.forEach(patient => {
            const option = document.createElement("option");
            option.value = patient.id;
            option.textContent = patient.name;
            select.appendChild(option);
        });
    });
}
