let balance = 5000;
const accNumber = "12345";
const accPin = "9999";

function login() {
  let inputAcc = document.getElementById("accNumber").value;
  let inputPin = document.getElementById("pin").value;

  if (inputAcc === accNumber && inputPin === accPin) {
    document.getElementById("login-section").classList.add("hidden");
    document.getElementById("menu-section").classList.remove("hidden");
    document.getElementById("user").innerText = inputAcc;
    document.getElementById("balance").innerText = balance;
  } else {
    alert("❌ Invalid account or PIN!");
  }
}

function deposit() {
  let amount = prompt("Enter deposit amount:");
  amount = parseInt(amount);
  if (!isNaN(amount) && amount > 0) {
    balance += amount;
    document.getElementById("balance").innerText = balance;
    alert("✅ ₹" + amount + " deposited successfully!");
  } else {
    alert("⚠️ Invalid amount!");
  }
}

function withdraw() {
  let amount = prompt("Enter withdrawal amount:");
  amount = parseInt(amount);
  if (!isNaN(amount) && amount > 0 && amount <= balance) {
    balance -= amount;
    document.getElementById("balance").innerText = balance;
    alert("💸 ₹" + amount + " withdrawn successfully!");
  } else {
    alert("⚠️ Invalid or insufficient balance!");
  }
}

function logout() {
  alert("👋 Logged out successfully!");
  document.getElementById("login-section").classList.remove("hidden");
  document.getElementById("menu-section").classList.add("hidden");
}
