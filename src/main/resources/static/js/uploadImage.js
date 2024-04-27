
    document.addEventListener('DOMContentLoaded', function() {
    const uploadButton = document.getElementById('uploadImage');
    uploadButton.addEventListener('click', function() {
    const fileInput = document.getElementById('imageFile');
    const file = fileInput.files[0]; // Getting the file from the input element
    if (!file) {
    alert('Please select a file to upload.');
    return;
}

    const formData = new FormData();
    formData.append('file', file);

    // Setting the API endpoint URL
    const apiUrl = 'http://localhost:8080/api/files/upload';

    // Use the Fetch API to send the file
    fetch(apiUrl, {
    method: 'POST',
    body: formData
})
    .then(response => {
    if (response.ok) {
    return response.text(); // or response.json() if your server responds with JSON
}
    throw new Error('Network response was not ok.');
})
    .then(data => {
    console.log('Success:', data);
    alert('Image uploaded successfully!');
})
    .catch(error => {
    console.error('Error:', error);
    alert('Error uploading image.');
});
});
});