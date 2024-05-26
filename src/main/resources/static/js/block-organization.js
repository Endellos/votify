let selectedOrganizationId = null;

function openBlockModal(organizationId) {
    selectedOrganizationId = organizationId;
    $('#blockModal').modal('show');
}

function blockOrganization() {
    const daysBlocked = $('#daysBlocked').val();
    const blockData = {
        id: selectedOrganizationId,
        blocked: true,
        daysBlocked: parseInt(daysBlocked, 10)
    };
    console.log(selectedOrganizationId);

    const xhr = new XMLHttpRequest();
    xhr.open('PATCH', `/api/organizations/${selectedOrganizationId}/block`, true);
    xhr.setRequestHeader('Content-Type', 'application/json');

    xhr.onreadystatechange = function () {
        if (xhr.readyState === 4) {
            if (xhr.status === 200) {
                $('#blockModal').modal('hide');
                alert('Organization blocked successfully');
                location.reload();
            } else {
                alert('Failed to block organization');
            }
        }
    };
    console.log(blockData);
    xhr.onerror = function () {
        console.error('Error:', xhr.statusText);
        alert('An error occurred');
    };

    xhr.send(JSON.stringify(blockData));
}
