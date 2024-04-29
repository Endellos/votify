    document.addEventListener('DOMContentLoaded', function() {
    // a Function to delete a file
    function deleteFile(blobName) {
        const apiUrl = `http://localhost:8080/delete/${blobName}`;

        fetch(apiUrl, {
            method: 'DELETE'
        })
            .then(response => {
                if (response.ok) {
                    return response.text();
                }
                throw new Error('Failed to delete the file.');
            })
            .then(message => {
                alert(message);
                console.log('Success:', message);
            })
            .catch(error => {
                console.error('Error:', error);
                alert('Error deleting file.');
            });
    }

    const deleteButton = document.getElementById('deleteButton');
    if (deleteButton) {
    deleteButton.addEventListener('click', function() {
    deleteFile('example-image.jpg');
});
}
});
