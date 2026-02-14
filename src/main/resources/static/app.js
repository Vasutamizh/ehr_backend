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
    document.getElementById("patientMsg").innerText = "Patient Added (Backend API required)";
}

function addRecord() {
    const patientId = document.getElementById("patientSelect").value;
    const data = document.getElementById("recordData").value;

    fetch(`${baseUrl}/patients/add?patientName=${patientId}&data=${data}&username=${currentUser}`, {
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
