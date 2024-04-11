import { csrfHeaderName, csrfToken } from 'static/util/csrf.js';

document.addEventListener('DOMContentLoaded', function() {
    // Add listener
    document.getElementById('passwordChangeForm').addEventListener('submit', async function(event) {
        event.preventDefault(); // Prevent submission

        // Get form data
        const formData = new FormData(this);

        // Validate passwords
        const newPassword = formData.get('newPassword');
        const confirmNewPassword = formData.get('confirmNewPassword');
        if (newPassword !== confirmNewPassword) {
            alert('New password and confirm password do not match');
            return;
        }

        // id from url
        const id = window.location.pathname.split('/').pop();

        try {
            // Send AJAX req
            const response = await fetch(`/api/organizations/${id}/change-password`, {
                method: 'PATCH',
                headers: {
                    'Content-Type': 'application/json',
                    Accept: 'application/json',
                    [csrfHeaderName]: csrfToken
                },
                body: JSON.stringify({
                    oldPassword: formData.get('oldPassword'),
                    newPassword: newPassword
                })
            });

            if (!response.ok) {
                throw new Error('Failed to change password');
            }

            const data = await response.json();
            alert('Password changed successfully');
            // done
        } catch (error) {
            console.error('Error:', error);
            alert('Failed to change password');
        }
    });
});
