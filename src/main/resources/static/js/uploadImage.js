document.addEventListener('DOMContentLoaded', function() {
    // Select the upload container div by its ID
    const uploadContainer = document.getElementById('upload-container');

    // Add a click event listener to the upload container
    uploadContainer.addEventListener('click', function() {
        // Get the file input element by its ID and trigger a click on it
        document.getElementById('file-upload').click();
    });
});
document.addEventListener('DOMContentLoaded', function() {
    function uploadImage() {
        const input = document.getElementById('file-input');
        const file = input.files[0];

        if (!file) {
            alert("Please select a file.");
            return;
        }

        const formData = new FormData();
        formData.append('file', file);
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