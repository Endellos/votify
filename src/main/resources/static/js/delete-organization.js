import {csrfToken, csrfHeaderName} from "../util/csrf";
document.addEventListener('DOMContentLoaded', function () {
    const deleteButton = document.querySelector('#delete-button');
    deleteButton.addEventListener('click', function () {
        const organizationId = deleteButton.getAttribute('data-id');
        deleteOrganization(organizationId);
    });
});

function deleteOrganization(id) {
    if (confirm("Are you sure you want to delete this organization?")) {
        console.log(id)
        fetch(`/api/organizations/${id}`, {
            method: 'DELETE',
            headers: {
                [csrfHeaderName]: csrfToken
            }
        },
            )
            .then(response => {
                if (response.status === 204) {
                    window.location.href = '/organization/all-organizations';
                } else if (response.status === 404) {
                    alert('Organization not found');
                } else {
                    alert('Error deleting organization');
                }
            });
    }
}
