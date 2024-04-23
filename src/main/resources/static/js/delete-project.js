const deleteButtons = document.querySelectorAll(".single-project-delete-button");

deleteButtons.forEach(button => {
    const projectId = button.getAttribute("project-id");

    button.addEventListener("click", async () => {
        try{
            const response = await fetch(`/api/projects/${projectId}`, {
                method: "DELETE"
            })
            if (response.status === 204){
                const project = button.closest(".single-project-container");
                project.remove();
            }
        }catch (e){
            console.error(e)
        }
    })
})