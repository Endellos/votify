document.addEventListener('DOMContentLoaded', function() {
    // Select the upload container div by its ID
    const uploadContainer = document.getElementById('upload-container');

    // Add a click event listener to the upload container
    uploadContainer.addEventListener('click', function() {
        // Get the file input element by its ID and trigger a click on it
        document.getElementById('file-upload').click();
    });
});