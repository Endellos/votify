import { csrfToken, csrfHeaderName } from "./csrf.js";

const uploadContainer = document.getElementById('upload-container');
uploadContainer.addEventListener('click', function () {
    document.getElementById('file-upload').click();
});

// function to upload the image after validating its extension
async function uploadImage() {
    const input = document.getElementById('file-upload');
    const file = input.files[0];

    if (!file) {
        alert("Please select a file.");
        return;
    }

    const validImageTypes = ['image/jpeg', 'image/png', 'image/jpg'];
    if (!validImageTypes.includes(file.type)) {
        alert("Invalid file type. Please select an image file (jpeg, png, gif).");
        return;
    }

    const formData = new FormData();
    formData.append('file', file);

    try {
        const response = await fetch('/upload', {
            method: 'POST',
            headers: {
                [csrfHeaderName]: csrfToken
            },
            body: formData
        });

        if (!response.ok) {
            throw new Error('Network response was not ok: ' + response.statusText);
        }

        const data = await response.json();
        console.log(data);
        alert('Upload successful!');
    } catch (error) {
        console.error('Error uploading the file:', error);
        alert('Upload failed.');
    }
}

const uploadButton = document.querySelector('button');
if (uploadButton) {
    uploadButton.addEventListener('click', uploadImage);
}
