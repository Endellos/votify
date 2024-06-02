
import {csrfToken, csrfHeaderName} from "../util/csrf";
const deletedButtons = document.querySelectorAll(".delete-bucket");

deletedButtons.forEach(button =>{
    button.addEventListener("click", async()=> {
        try {
            const facilitatorName = button.parentElement.querySelector(".name").innerText;
            const response = await fetch("/api/organizations/facilitator", {
                method: "delete",
                headers: {
                    "Content-Type": "application/json",
                    [csrfHeaderName]: csrfToken
                },
                body: JSON.stringify({username: facilitatorName})
            });

            if (response.status === 204) {
                const facilitator = button.closest(".facilitator-item");
                facilitator.remove();
            }
        }catch(e){
            console.error(e.message);
        }
    })
})

const addFacilitator = document.querySelector(".add-button");
addFacilitator.addEventListener("click", () => {
    window.location.href = "/register/facilitator";
})
