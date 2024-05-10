console.log("HERE")

const privacyButton = document.querySelector('.privacy-statement');
const close = document.querySelector('.close-button');

privacyButton.addEventListener('click', () => {
    document.getElementById('privacyModal').style.display = 'block';
});

close.addEventListener('click', () => {
    document.getElementById('privacyModal').style.display = 'none';
})
