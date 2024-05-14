const flows = document.querySelectorAll(".flow-item");
const up = document.querySelector("#up");
const down = document.querySelector("#down");

const installationId = document.querySelector(".flow-container").getAttribute("installationId");


let mainIndex = 2;

up.addEventListener("click", () => {
    if (mainIndex - 2 === 0) {
        up.disabled = true;
        return
    }
    if (mainIndex > 0) {
        mainIndex--;
        updateFlowSizes();
    }
    down.disabled = false;
});

down.addEventListener("click", () => {
    if (mainIndex + 2 === flows.length - 1) {
        down.disabled = true;
        return
    }
    if (mainIndex < flows.length - 1) {
        mainIndex++;
        updateFlowSizes();
    }
    up.disabled = false;
});

function updateFlowSizes() {
    flows.forEach((flow, index) => {
        if (index === mainIndex) {
            flow.classList.remove("secondary", "third");
            flow.classList.add("main", "visible");
        } else if (Math.abs(index - mainIndex) === 1) {
            flow.classList.remove("main", "third");
            flow.classList.add("secondary", "visible");
        } else if (Math.abs(index - mainIndex) === 2) {
            flow.classList.remove("main", "secondary");
            flow.classList.add("visible", "third");
        } else {
            flow.classList.remove("main", "secondary", "third", "visible");
            flow.classList.add("unvisible");
        }
    });
}

flows.forEach(flow => {
    flow.addEventListener("click", async (event) => {
        try {
            const flowItem = event.target.closest(".flow-item");
            const flowId = flowItem.getAttribute("flow-id");
            const requestBody = {
                installationId: installationId,
                flowId: flowId
            }

            const response = await fetch(`/api/interaction-session/start`, {
                headers: {
                    "Content-Type": "application/json",
                    "Accept": "application/json"
                },
                method: "POST",
                body: JSON.stringify(requestBody)
            })

            if (response.status === 200) {
                window.location.href = `/installation/${installationId}/flow/${flowId}`;

            } else {
                throw new Error("Could not start session")
            }

        } catch (e) {

        }
    })
})

updateFlowSizes();