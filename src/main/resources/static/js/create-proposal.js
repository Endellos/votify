import {csrfToken, csrfHeaderName} from "./csrf.js";
document.addEventListener('DOMContentLoaded', () => {
    const proposalForm = document.getElementById('proposalForm');
    const loadingSpinner = document.getElementById('loadingSpinner'); // Assuming you have a loading spinner element

    proposalForm.addEventListener('submit', async (event) => {
        event.preventDefault();

        const formData = new FormData(proposalForm);

        try {
            // Show loading spinner
            loadingSpinner.style.opacity = '1';

            const response = await fetch(`/api/proposals/add`, {
                method: 'POST',
                body: formData,
                headers: {
                    [csrfHeaderName]: csrfToken
                }

            });

            if (response.status === 201) {
                console.log("Submission is successful");
                showSuccessAnimation();
            } else {
                throw new Error('Failed to submit the proposal');
            }
        } catch (error) {
            console.error(error.message);
        } finally {
            loadingSpinner.style.opacity = '0';
        }
    });
});

function showSuccessAnimation() {
    // Add your animation logic here
    const successMessage = document.createElement('div');
    successMessage.textContent = 'Submission successful!';
    successMessage.classList.add('success-animation');
    document.body.appendChild(successMessage);

    // Remove the success message after a delay
    setTimeout(() => {
        successMessage.remove();
        window.location.reload();
    }, 3000);
}
