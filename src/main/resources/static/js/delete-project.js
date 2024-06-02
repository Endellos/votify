
import {csrfToken, csrfHeaderName} from "../util/csrf";
const deleteButtons = document.querySelectorAll(".single-project-delete-button");
const confirmationOverlay = document.querySelector(".confirmation");
const yesButton = document.getElementById("yesDelete");
const noButton = document.getElementById("noDontDelete");

deleteButtons.forEach(button => {
    button.addEventListener("click", () => {
        const projectId = button.getAttribute("project-id");
        // alert(projectId);
        confirmationOverlay.style.display = 'block';

        yesButton.onclick = () => deleteProject(projectId, button);

        noButton.onclick = () => confirmationOverlay.style.display = 'none';
    });
});

confirmationOverlay.addEventListener("click", (e) => {
    if (e.target === confirmationOverlay) {
        confirmationOverlay.style.display = 'none';
    }});

async function deleteProject(projectId, button) {
    try {
        const response = await fetch(`/api/projects/${projectId}`, {
            method: "DELETE",
            headers: {[csrfHeaderName]: csrfToken}
        });
        if (response.status === 204) {
            const project = button.closest(".single-project-container");
            project.remove();
            confirmationOverlay.style.display = 'none';
        }
    } catch (e) {
        console.error(e);
    }
}
