const installations = document.querySelectorAll(".installation-item");

installations.forEach(installation => {
    installation.addEventListener("click", () =>{
        const installationId = installation.getAttribute("installationId");
        console.log(installationId)
        window.location.href = `/interaction-session/${installationId}/notes`;
    })
})
