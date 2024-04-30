document.addEventListener('DOMContentLoaded', function() {
    const uploadButton = document.getElementById('uploadImage');
    uploadButton.addEventListener('click', async function() {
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

        try {
            const response = await fetch(apiUrl, {
                method: 'POST',
                body: formData
            });

            if (response.ok) {
                const data = await response.text();
                console.log('Success:', data);
                alert('Image uploaded successfully!');
            } else {
                throw new Error('Network response was not ok.');
            }
        } catch (error) {
            console.error('Error:', error);
            alert('Error uploading image.');
        }
    });
});
