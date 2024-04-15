const passwordInput = document.getElementById('password');
const passwordRepeatInput = document.getElementById('password-repeat');
const passwordNotification = document.querySelector(".repeat-password-notification");

function checkPasswordsMatch() {
    const password = passwordInput.value;
    const passwordRepeat = passwordRepeatInput.value;

    if (password !== passwordRepeat) {
        passwordNotification.innerHTML = "<p class='notification'>Passwords do not match</p>";
        passwordInput.value = "";
        passwordRepeatInput.value = "";
    } else {
        passwordNotification.innerHTML = ""; // Clear the notification if passwords match
    }
}

passwordRepeatInput.addEventListener('blur', checkPasswordsMatch);
