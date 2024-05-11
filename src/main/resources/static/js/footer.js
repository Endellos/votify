const privacyButton = document.querySelector('.privacy-statement');
const overlay = document.getElementById('overlay');
const privacyModal = document.getElementById('privacyModal');

privacyButton.addEventListener('click', () => {
    privacyModal.style.display = 'block';
    overlay.style.display = 'block';
});

overlay.addEventListener('click', () => {
    privacyModal.style.display = 'none';
    overlay.style.display = 'none';
});

privacyModal.addEventListener('click', (e) => {
    e.stopPropagation();
});

document.addEventListener('keydown', (event) => {
    if (event.key === "Escape") {  // Check if the key is the Escape key
        if (privacyModal.style.display === 'block') {
            privacyModal.style.display = 'none';
            overlay.style.display = 'none';
        }
    }
});
