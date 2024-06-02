import {csrfToken, csrfHeaderName} from "../util/csrf";

document.addEventListener('DOMContentLoaded', function() {
    const overlay = document.getElementById('statement-overlay');
    const modal = document.getElementById('statementModal');
    const input = document.getElementById('fullWidthInput');
    const clearButton = document.getElementById('clearButton');
    const saveButton = document.getElementById('saveButton');
    const warningOverlay = document.getElementById('warningOverlay');
    const warningModal = document.getElementById('warningModal');
    const okButton = document.getElementById('okButton');

    // function to show warning overlay
    function showWarning() {
        warningModal.style.display = 'block';
        warningOverlay.style.display = 'block';
    }

    okButton.addEventListener('click', function() {
        warningOverlay.style.display = 'none';
        warningModal.style.display = 'none';
    });

    document.querySelectorAll('.edit-flow-item').forEach(item => {
        item.addEventListener('click', function() {
            // geting the flowId and projectId from the attributes of the clicked item
            const flowId = this.getAttribute('flow-id');
            const projectId = this.getAttribute('project-id');

            // saving flowId and projectId as data attributes on the save button for later use
            saveButton.setAttribute('data-flow-id', flowId);
            saveButton.setAttribute('data-project-id', projectId);

            //  checking if a statement already exists for this flow
            fetch(`/api/statement/${flowId}`)
                .then(response => {
                    if(response.ok) {
                        return response.json();
                    } else {
                        throw new Error('No existing statement found.');
                    }
                })
                .then(data => {
                    if(data) {
                        // showing error if the statement already exist a warning
                        showWarning();
                    } else {
                        overlay.style.display = 'block';
                        modal.style.display = 'block';
                        input.focus();
                    }
                })
                .catch(error => {
                    console.error('Error checking for existing statement:', error);
                    overlay.style.display = 'block';
                    modal.style.display = 'block';
                    input.focus();
                });
        });
    });

    clearButton.addEventListener('click', function() {
        input.value = '';
    });

    saveButton.addEventListener('click', function() {
        const statementContent = input.value;
        const flowId = this.getAttribute('data-flow-id');
        const requestData = { statement: statementContent };

        // POST
        fetch(`/api/statement/${flowId}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                [csrfHeaderName]: csrfToken
            },
            body: JSON.stringify(requestData)
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error('Network response was not ok: ' + response.statusText);
                }
                return response.json();
            })
            .then(data => {
                console.log('Data saved:', data);
                overlay.style.display = 'none';
                modal.style.display = 'none';
            })
            .catch(error => {
                console.error('Error saving data:', error);
            });
    });

    overlay.addEventListener('click', function(e) {
        if (e.target === overlay) {
            overlay.style.display = 'none';
            modal.style.display = 'none';
        }
    });

    warningOverlay.addEventListener('click', function(e) {
        if (e.target === warningOverlay) {
            warningOverlay.style.display = 'none';
            warningModal.style.display = 'none';
        }
    });
});
