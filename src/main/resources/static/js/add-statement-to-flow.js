document.addEventListener('DOMContentLoaded', function() {
    const overlay = document.getElementById('statement-overlay');
    const modalToInputTheStatement = document.getElementById('statementModal');
    const editStatementOverlay = document.getElementById('fullWidthInput');
    const clearTextButton = document.getElementById('clearButton');
    const saveStatementButton = document.getElementById('saveButton');
    const warningOverlayNoStatementCanAdd = document.getElementById('warningOverlay');
    const warningWindowNoStatementCanAdd = document.getElementById('warningModal');
    const okButtonInsideTheWarningWindow = document.getElementById('okButton');

    // function to show warning overlay
    function showWarning() {
        warningWindowNoStatementCanAdd.style.display = 'block';
        warningOverlayNoStatementCanAdd.style.display = 'block';
    }

    okButtonInsideTheWarningWindow.addEventListener('click', function() {
        warningOverlayNoStatementCanAdd.style.display = 'none';
        warningWindowNoStatementCanAdd.style.display = 'none';
    });


    document.addEventListener('keydown', function(event) {
        const warningOverlay = document.getElementById('warningOverlay');
        if (event.key === 'Escape') {
            warningOverlay.style.display = 'none';
            warningWindowNoStatementCanAdd.style.display = 'none';
            overlay.style.display = 'none';
            modalToInputTheStatement.style.display = 'none';
        }
    });

    function closeOverlay() {
        document.getElementById('warningOverlay').style.display = 'none';
    }


    document.querySelectorAll('.edit-flow-item').forEach(item => {
        item.addEventListener('click', function() {
            // geting the flowId and projectId from the attributes of the clicked item
            const flowId = this.getAttribute('flow-id');
            const projectId = this.getAttribute('project-id');

            // saving flowId and projectId as data attributes on the save button for later use
            saveStatementButton.setAttribute('data-flow-id', flowId);
            saveStatementButton.setAttribute('data-project-id', projectId);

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
                        modalToInputTheStatement.style.display = 'block';
                        editStatementOverlay.focus();
                    }
                })
                .catch(error => {
                    console.error('Error checking for existing statement:', error);
                    overlay.style.display = 'block';
                    modalToInputTheStatement.style.display = 'block';
                    editStatementOverlay.focus();
                });
        });
    });

    clearTextButton.addEventListener('click', function() {
        editStatementOverlay.value = '';
    });

    saveStatementButton.addEventListener('click', function() {
        const statementContent = editStatementOverlay.value;
        const flowId = this.getAttribute('data-flow-id');
        const requestData = { statement: statementContent };

        // POST
        fetch(`/api/statement/${flowId}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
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
                modalToInputTheStatement.style.display = 'none';
            })
            .catch(error => {
                console.error('Error saving data:', error);
            });
    });

    overlay.addEventListener('click', function(e) {
        if (e.target === overlay) {
            overlay.style.display = 'none';
            modalToInputTheStatement.style.display = 'none';
        }
    });

    warningOverlayNoStatementCanAdd.addEventListener('click', function(e) {
        if (e.target === warningOverlayNoStatementCanAdd) {
            warningOverlayNoStatementCanAdd.style.display = 'none';
            warningWindowNoStatementCanAdd.style.display = 'none';
        }
    });
});
