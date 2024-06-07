import {csrfToken, csrfHeaderName} from "./csrf.js";

const changeButton = document.querySelector(".update-info");
const changePasswordButton = document.querySelector(".change-password-button");
const confirmation = document.querySelector(".confirmation-container");
const notEqualPasswords = document.querySelector(".not-equal-passwords");

async function updateOrganization(req) {
    try {
        const response = await fetch("/api/organizations", {
            method: "PATCH",
            headers: {
                "Content-Type": "application/json",
                [csrfHeaderName]: csrfToken
            },
            body: JSON.stringify(req)
        });

        if (response.status === 200) {
            console.log("Organization updated successfully");
            return response.status;
        }
    } catch (e) {
        console.error(e);
    }
}

async function updatePassword(req) {
    try {
        const response = await fetch("/api/organizations/change-password", {
            method: "PATCH",
            headers: {
                "Content-Type": "application/json",
                [csrfHeaderName]: csrfToken
            },
            body: JSON.stringify(req)
        });

        if (response.status === 200) {
            console.log("Password updated successfully");
            return response.status;
        }
    } catch (e) {
        console.error(e);
    }
}

function confirmSuccessfulRequests() {
    confirmation.style.display = "block";
    setTimeout(() => {
        confirmation.style.display = "none";
    }, 3000);

}
if (changeButton) {
changeButton.addEventListener("click", async () => {
    const description = document.querySelector("#description-text-area");
    const orgType = document.querySelector("#organization-select-type");

    const requestBodyOrg = {
        description: description.value,
        orgType: orgType.value,
    };

    const orgStatus = await updateOrganization(requestBodyOrg);

    if (orgStatus === 200) {
        confirmSuccessfulRequests();
    }
});}


changePasswordButton.addEventListener("click", async () => {
    const newPassword = document.querySelector("#new-password");
    const repeatPassword = document.querySelector("#repeat-password");

    if (newPassword.value !== repeatPassword.value) {
        notEqualPasswords.style.display = "block";
    } else {
        notEqualPasswords.style.display = "none";

        const requestBodyUser = {
            password: newPassword.value
        };

        const passStatus = await updatePassword(requestBodyUser);

        if (passStatus === 200) {
            confirmSuccessfulRequests();
        }

        newPassword.value = "";
        repeatPassword.value = "";
    }
});

