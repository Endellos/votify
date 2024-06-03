import {csrfToken, csrfHeaderName} from "./csrf.js";

const changeButton = document.querySelector(".change-button");
const confirmation = document.querySelector(".confirmation-container");
const changePassword = document.querySelector(".facilitator-password-change");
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

changeButton.addEventListener("click", async () => {

    const description = document.querySelector("#description-text-area");
    const orgType = document.querySelector("#organization-select-type");
    const newPassword = document.querySelector("#new-password");
    const repeatPassword = document.querySelector("#repeat-password");
    const notEqualPasswords = document.querySelector(".not-equal-passwords");
    const requestBodyOrg = {
        description: description.value,
        orgType: orgType.value,
    };

    const requestBodyUser = {
        password: newPassword.value
    };


    let orgStatus;
    let passStatus;
    if (newPassword.value !== repeatPassword.value) {
        notEqualPasswords.style.display = "block";
    } else {
        notEqualPasswords.style.display = "none";

        if (newPassword.value === "") {
            orgStatus = await updateOrganization(requestBodyOrg);
        } else {
            orgStatus = await updateOrganization(requestBodyOrg);
            passStatus = await updatePassword(requestBodyUser);
        }
    }

    newPassword.value = "";
    repeatPassword.value = "";


    if (orgStatus === 200 || (passStatus === 200 && orgStatus === 200)) {
        confirmSuccessfulRequests();
    }

});

changePassword.addEventListener("click", async () => {});
