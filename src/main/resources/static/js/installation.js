import {csrfToken, csrfHeaderName} from "../util/csrf";
const addInstallation = document.querySelector('.add-button');

addInstallation.addEventListener('click', () => {
    window.location.href = '/installation/add';
});

const removeInstallations = document.querySelectorAll('.delete-bucket');

removeInstallations.forEach(button  => {
   button.addEventListener('click', async () => {
       try{
           const installationId = button.getAttribute('installationId');
           console.log(installationId);
            const response = await fetch(`/api/installation/${installationId}`, {
               method: 'DELETE',
                headers: {
                    "Content-Type": "application/json",
                    [csrfHeaderName]: csrfToken
                }
           });
            if (response.status === 204){
                const installation = button.closest('.installation-item');
                installation.remove();
            }
       }catch (e) {
           console.error(e.message);
       }
   })
})
