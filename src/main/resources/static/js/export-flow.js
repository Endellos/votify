

const exportButtons = document.querySelectorAll(".export-flow");

exportButtons.forEach(button => {
    button.addEventListener("click", async function () {
        const flowId = this.getAttribute("flow-id");
        const projectId = this.getAttribute("project-id");
        const flowName = this.getAttribute("flow-name");

        if (flowId) {
            try {
                console.log(`Initiating export for Flow ID: ${flowId}, Project ID: ${projectId}`);
                const response = await fetch(`/api/flow/export/${flowId}`);
                if (!response.ok) {
                    throw new Error(`HTTP error! status: ${response.status}`);
                }

                let data;
                try {
                    data = await response.json();
                } catch (jsonError) {
                    const text = await response.text(); // Get the raw text response for debugging
                    throw new Error(`Invalid JSON response: ${text}`);
                }

                console.log("Export data:", data);
                window.location.href = '/api/flow/export/download/' + flowName + '.txt';
            } catch (error) {
                console.error('Error during export:', error);
                alert(`An error occurred during the export process: ${error.message}\nCheck the console for more details.`);
            }
        } else {
            const errorMessage = "Flow ID or Project ID not found!";
            console.error(errorMessage);
            alert(errorMessage);
        }
    });
});
