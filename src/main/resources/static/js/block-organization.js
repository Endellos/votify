let selectedOrganizationId = null;

export function openBlockModal(organizationId) {
    selectedOrganizationId = organizationId;
    $('#blockModal').modal('show');
}

export async function blockOrganization() {
    const daysBlocked = $('#daysBlocked').val();
    const blockData = {
        id: selectedOrganizationId,
        blocked: true,
        daysBlocked: parseInt(daysBlocked, 10)
    };

    console.log(selectedOrganizationId);
    console.log(blockData);

    try {
        const response = await fetch(`/api/organizations/${selectedOrganizationId}/block`, {
            method: 'PATCH',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(blockData)
        });

        if (response.ok) {
            $('#blockModal').modal('hide');
            alert('Organization blocked successfully');

            location.reload();
        } else {
            throw new Error('Failed to block organization');
        }
    } catch (e) {
        console.error('Error:', e.message);
        alert('An error occurred');
    }
}

document.addEventListener('DOMContentLoaded', () => {
    document.querySelectorAll('.btn-primary[data-organization-id]').forEach(button => {
        button.addEventListener('click', () => {
            const organizationId = button.getAttribute('data-organization-id');
            openBlockModal(organizationId);
        });
    });

    document.querySelector('#blockOrganizationButton').addEventListener('click', blockOrganization);
});
