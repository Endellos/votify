import {csrfToken, csrfHeaderName} from "../util/csrf";
let selectedOrganizationId = null;

export function openBlockModal(organizationId) {
    selectedOrganizationId = organizationId;
    $('#blockModal').modal('show');
}

export function openUnblockModal(organizationId) {
    selectedOrganizationId = organizationId;
    $('#unblockModal').modal('show');
}

export async function blockOrganization() {
    const daysBlocked = $('#daysBlocked').val();
    const blockData = {
        id: selectedOrganizationId,
        blocked: true,
        daysBlocked: parseInt(daysBlocked, 10)
    };

    try {
        const response = await fetch(`/api/organizations/${selectedOrganizationId}/block`, {
            method: 'PATCH',
            headers: {
                'Content-Type': 'application/json',
                [csrfHeaderName]: csrfToken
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

export async function unblockOrganization() {
    const unblockData = {
        id: selectedOrganizationId,
    };

    try {
        const response = await fetch(`/api/organizations/${selectedOrganizationId}/unblock`, {
            method: 'PATCH',
            headers: {
                'Content-Type': 'application/json',
                [csrfHeaderName]: csrfToken
            },
            body: JSON.stringify(unblockData)
        });

        if (response.ok) {
            $('#unblockModal').modal('hide');
            alert('Organization unblocked successfully');

            location.reload();
        } else {
            throw new Error('Failed to unblock organization');
        }
    } catch (e) {
        console.error('Error:', e.message);
        alert('An error occurred');
    }
}

document.addEventListener('DOMContentLoaded', () => {
    document.querySelectorAll('.btn-primary.block[data-organization-id]').forEach(button => {
        button.addEventListener('click', () => {
            const organizationId = button.getAttribute('data-organization-id');
            openBlockModal(organizationId);
        });
    });

    document.querySelectorAll('.btn-primary.unblock[data-organization-id]').forEach(button => {
        button.addEventListener('click', () => {
            const organizationId = button.getAttribute('data-organization-id');
            openUnblockModal(organizationId);
        });
    });

    document.querySelector('#blockOrganizationButton').addEventListener('click', blockOrganization);
    document.querySelector('#unblockOrganizationButton').addEventListener('click', unblockOrganization);
});
