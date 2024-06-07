// import {csrfToken, csrfHeaderName} from "./csrf.js";
// document.addEventListener('DOMContentLoaded', function() {
//     // an async function to delete a file
//     async function deleteFile(blobName) {
//         const apiUrl = `http://localhost:8080/delete/${blobName}`;
//         try {
//             const response = await fetch(apiUrl, {
//                 method: 'DELETE',
//                 headers: {
//                     [csrfHeaderName]: csrfToken
//                 }
//             });
//             if (!response.ok) {
//                 throw new Error('Failed to delete the file.');
//             }
//             const message = await response.text();
//             alert(message);
//             console.log('Success:', message);
//         } catch (error) {
//             console.error('Error:', error);
//             alert('Error deleting file.');
//         }
//     }
//
//     const deleteButton = document.getElementById('deleteButton');
//     if (deleteButton) {
//         deleteButton.addEventListener('click', function() {
//             deleteFile('example-image.jpg').then(r => console.log(r));
//         });
//     }
// });
