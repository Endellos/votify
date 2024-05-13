const installations = document.querySelectorAll(".installation-item");

installations.forEach(installation => {
    installation.addEventListener("click", () =>{
        const interactionSessionId = installation.getAttribute("interactionSessionId");
        console.log(interactionSessionId)
        window.location.href = `/interaction-session/${interactionSessionId}/notes`;
    })
})
