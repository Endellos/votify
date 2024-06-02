import {csrfToken, csrfHeaderName} from "../util/csrf";
const notesForm = document.querySelector(".notes-form");

notesForm.addEventListener("submit", async (e) => {
    try {
        e.preventDefault();

        const age = document.getElementById("age");
        const educationLevel = document.getElementById("educationLevel");
        const maritalStatus = document.getElementById("maritalStatus");
        const additionalInfo = document.getElementById("text");
        const interactionSessionId = notesForm.getAttribute("interactionSessionId");

        const requestBody = {
            age: age.value,
            educationLevel: educationLevel.value,
            maritalStatus: maritalStatus.value,
            additionalInfo: additionalInfo.value
        };


        const response = await fetch(`/api/interaction-session/${interactionSessionId}/notes`, {
            headers: {
                "Content-Type": "application/json",
                "Accept": "application/json",
                [csrfHeaderName]: csrfToken
            },
            method: "POST",
            body: JSON.stringify(requestBody)
        })

        if (response.status === 201) {
            console.log("Notes added successfully");
            window.location.href = "/interaction-session";
        }

    }catch (e){
        console.error(e.message);
    }

})
