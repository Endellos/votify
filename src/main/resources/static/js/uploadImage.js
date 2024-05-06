document.addEventListener('DOMContentLoaded', function() {
    // Trigger file selection when upload container is clicked
    const uploadContainer = document.getElementById('upload-container');
    uploadContainer.addEventListener('click', function() {
        document.getElementById('file-upload').click();
    });

    // function to upload the image after validating its extension
    function uploadImage() {
        const input = document.getElementById('file-input');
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

        // fetch API to send the form data
        fetch('/upload', {
            method: 'POST',
            body: formData
        })
            .then(response => response.json())
            .then(data => {
                console.log(data);
                alert('Upload successful!');
            })
            .catch(error => {
                console.error('Error uploading the file:', error);
                alert('Upload failed.');
            });
    }

    const uploadButton = document.querySelector('button');
    if (uploadButton) {
        uploadButton.addEventListener('click', uploadImage);
    }
});
