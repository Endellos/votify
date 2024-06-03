import {csrfToken, csrfHeaderName} from "./csrf.js";
const removeButtons = document.querySelectorAll(".removeFlow");
const addButtons = document.querySelectorAll(".addFlow"); // Use querySelectorAll to select all elements with class .addFlow
const installationId = document.querySelector(".main-section").getAttribute("installationId");
const confirmation = document.querySelector(".confirmation-container");
const orgFlows = document.querySelector("#organizationFlows");

removeButtons.forEach(button => {
    button.addEventListener("click", () => removeFlow(button)); // Pass the button to the removeFlow function
});

async function removeFlow(button) {
    try {
        const flowItem = button.closest(".flow-item");
        const flowId = flowItem.getAttribute("flowId");
        const response = await fetch(`/api/installation/${installationId}/flows/${flowId}`, {
            method: "DELETE",
            headers: {
                "Content-Type": "application/json",
                [csrfHeaderName]: csrfToken
            }
        });

        if (response.status === 204) {
            flowItem.remove();
        }
    } catch (e) {
        console.error(e.message);
    }
}

addButtons.forEach(button => {
    button.addEventListener("click", async () => {
        try {
            const flowItem = button.closest(".flow-item");
            const flowId = flowItem.getAttribute("flowId");
            const response = await fetch(`/api/installation/${installationId}/flows/${flowId}`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Accept": "application/json",
                    [csrfHeaderName]: csrfToken
                }
            });

            console.log(response)
            if (response.status === 409) {
                flowIsAlreadyAssigned();
            } else if (response.status === 200) {
                const responseJson = await response.json();
                addFlowItem(responseJson);
            }
        } catch (e) {
            console.error(e.message);
        }
    });
});

function flowIsAlreadyAssigned() {
    confirmation.style.display = "block";
    setTimeout(() => {
        confirmation.style.display = "none";
    }, 5000);

}

function addFlowItem(flow) {
    const flowItem = document.createElement('div');
    flowItem.className = 'flow-item';
    flowItem.setAttribute('flowId', flow.id);

    const flowInfo = document.createElement('div');
    flowInfo.className = 'flow-info';

    const flowName = document.createElement('span');
    flowName.className = 'flow-name';
    flowName.textContent = flow.name;

    const flowType = document.createElement('span');
    flowType.className = 'flow-type';
    flowType.textContent = flow.flowType;

    flowInfo.append(flowName, flowType);

    const removeButton = document.createElement('span');
    removeButton.className = 'removeFlow';
    removeButton.textContent = '-';
    removeButton.addEventListener('click', () => removeFlow(removeButton)); // Pass the removeButton to the removeFlow function

    flowItem.append(flowInfo, removeButton);

    orgFlows.appendChild(flowItem);
}
