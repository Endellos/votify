import {csrfToken, csrfHeaderName} from "../util/csrf";


document.addEventListener('DOMContentLoaded', function() {
    setupEventListeners();
});



function setupEventListeners() {
    const changePasswordButton = document.getElementById('changePasswordButton');
    if (changePasswordButton) {
        changePasswordButton.addEventListener('click', async () => {
            const newPassword = document.getElementById('newPassword').value;
            const confirmNewPassword = document.getElementById('confirmNewPassword').value;
            if (newPassword !== confirmNewPassword) {
                alert('The passwords entered do not match. Please try again.');
                return; // this way we stop to make a request on the client side
            }
            try {
                const message = await changePassword(newPassword, confirmNewPassword);
                alert(message); // success message
            } catch (error) {
                alert(error.message); // error message from the catch blocks in async functions
            }
        });
    }
}

async function changePassword(newPassword, confirmNewPassword) {
    const url = '/api/organizations/change-password';
    const requestBody = JSON.stringify({
        newPassword: newPassword,
        confirmNewPassword: confirmNewPassword
    });

    const fetchOptions = {
        method: 'PATCH',
        headers: {
            'Content-Type': 'application/json',
            'Accept': 'application/json',
            [csrfHeaderName]: csrfToken
        },
        body: requestBody
    };

    try {
        const response = await fetchPasswordChange(url, fetchOptions);
        console.log(response); // logging the response
    } catch (error) {
        console.error('Failed to change password:', error); // handling the error in password change attempt
    }
}






// to fetch the password change request
async function fetchPasswordChange(url, options) {
    try {
        const response = await fetch(url, options);

        if (response.status === 204) {
            return 'Password changed successfully.';
        } else if (response.status === 400) {
            throw new Error('Bad request. Please check the passwords match and meet the requirements.');
        } else if (response.status === 404) {
            throw new Error('User not found.');
        } else {
            throw new Error('Failed to change password due to server error.');
        }
    } catch (error) {
        // throw the error sgain to be handled by the caller
        throw error;
    }
}




