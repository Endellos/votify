const changeButton = document.querySelector(".change-button");
const confirmation = document.querySelector(".confirmation-container");

async function updateOrganization(req){
    try{
        const response = await fetch("/api/organizations", {
            method: "PATCH",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(req)
        })

        if (response.status === 200){
            console.log("Record updated successfully");
            confirmation.style.display = "block";
            setTimeout(() => {
                confirmation.style.display = "none";
            }, 3000);
        }
    }catch (e) {
        console.error(e)
    }
}

async function updatePassword(req){
    try{
        const response = await fetch("/api/organizations", {
            method: "PATCH",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(req)
        })

        if (response.status === 200){
            console.log("Record updated successfully");
            confirmation.style.display = "block";
            setTimeout(() => {
                confirmation.style.display = "none";
            }, 3000);
        }
    }catch (e) {
        console.error(e)
    }
}

changeButton.addEventListener("click", async () => {
    const description = document.querySelector("#description-text-area");
    const orgType = document.querySelector("#organization-select-type");
    const newPassword = document.querySelector("#new-password");
    const repeatPassword = document.querySelector("#repeat-password");
    const notEqualPasswords = document.querySelector(".not-equal-passwords");
    let requestBody = {};
    if(newPassword.value === ""){
        requestBody = {
            description: description.value,
            orgType: orgType.value,
        }
    }else {
        requestBody = {
            description: description.value,
            orgType: orgType.value,
            password: newPassword.value
        };
    }

    if (newPassword.value !== repeatPassword.value) {
        notEqualPasswords.style.display = "block";
    } else {
        notEqualPasswords.style.display = "none";
        await updateOrganization(requestBody);
        newPassword.value = "";
        repeatPassword.value = "";
    }
});
