import {csrfToken, csrfHeaderName} from "../util/csrf";
document.addEventListener('DOMContentLoaded', function() {

    const editStatementOverlay = document.getElementById('editStatementOverlay');
    const editStatementModal = document.getElementById('editStatementModal');
    const editInput = document.getElementById('editInput');
    const editButton = document.getElementById('editButton');

    function openEditModal(statement) {
        editInput.value = statement;
        editStatementOverlay.style.display = 'block';
        editStatementModal.style.display = 'block';
    }

    editStatementOverlay.addEventListener('click', function() {
        editStatementOverlay.style.display = 'none';
        editStatementModal.style.display = 'none';
    });

    document.querySelectorAll('.edit-flow-statement').forEach(item => {
        item.addEventListener('click', function() {
            const flowId = this.getAttribute('flow-id');
            fetch(`/api/statement/${flowId}`)
                .then(response => response.json())
                .then(data => {
                    if (data) {
                        openEditModal(data.statement);
                    } else {
                        console.error('No statement found for this flow');
                    }
                })
                .catch(error => {
                    console.error('Error retrieving statement:', error);
                });
        });
    });

    editButton.addEventListener('click', function() {
        const questionMark = document.getElementById('edit-flow-statement');
        const flowId = questionMark.getAttribute('flow-id');
        const updatedStatement = editInput.value;
        fetch(`/api/statement/${flowId}`, {
            method: 'PATCH',
            headers: {
                'Content-Type': 'application/json',
                [csrfHeaderName]: csrfToken
            },
            body: JSON.stringify({ statement: updatedStatement })
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error('Network response was not ok');
                }
                return response.json();
            })
            .then(data => {
                console.log('Statement updated:', data);
                editStatementOverlay.style.display = 'none';
                editStatementModal.style.display = 'none';
            })
            .catch(error => {
                console.error('Error updating statement:', error);
            });
    });
});
