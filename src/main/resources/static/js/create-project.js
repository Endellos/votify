// const createProjectButton = document.querySelector(".create-project-button");
//
// createProjectButton.addEventListener("click", async () => {
//     const title = document.querySelector(".project-title").value;
//     const votes = document.querySelector(".votes").value;
//     const description = document.querySelector(".description").value;
//
//     const responseBody = {
//         title,
//         votes,
//         description
//     }
//
//     console.log(responseBody)
//
//     try{
//         const response = await fetch(`/api/projects}`, {
//                 method:"POST",
//                 headers : {
//                     "Content-Type": "application/json",
//                     "Accept": "application/json"
//                 },
//                 body : JSON.stringify(responseBody)
//             });
//
//         if(response.status === 201){
//             console.log("Project has been created");
//             // TODO: configure redirection to the create subtheme page
//             window.location.href = '/project/create-subtheme'
//         }
//             // TODO: configure error handling. Redirection on the custom error page
//     }catch(e){
//         console.error(e.message);
//     }
// } )
