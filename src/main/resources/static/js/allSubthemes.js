import {csrfToken, csrfHeaderName} from "../util/csrf";
const deleteBuckets = document.querySelectorAll(".delete-flow-item");

deleteBuckets.forEach(bucket => {
    bucket.addEventListener("click", async() => {
        try{
            const flowId = bucket.getAttribute('flow-id');
            const projectId = bucket.getAttribute('project-id');

            const response = await fetch(`/api/${projectId}/flows/${flowId}`, {
                method:"DELETE",
                headers: {
                    [csrfHeaderName]: csrfToken
                }
            });


            if(response.status === 204){
                const flowItem = bucket.closest('.flow-item');
                flowItem.remove();
            }
        }catch (e) {
            console.error(e.message);
        }
    })
})

const toggleSwitches = document.querySelectorAll(".switch input[type='checkbox']");

toggleSwitches.forEach(function (checkbox) {
    checkbox.addEventListener("change", async() => {
        try{
            const flowId = checkbox.getAttribute("flow-id");
            const projectId = checkbox.getAttribute("project-id");
            const isActive = checkbox.checked;
            const switchLabel = checkbox.closest(".switch");

            changeSwitchColor(isActive, switchLabel)

            const requestBody ={
                flowId: flowId,
                isActive: isActive,
            }

            const response = await fetch(`/api/${projectId}/flows`, {
                method: "PATCH",
                headers: {
                    "Content-Type": "application/json",
                    "Accept": "application/json",
                    [csrfHeaderName]: csrfToken
                },
                body: JSON.stringify(requestBody)
            })

            if(response.status === 204){
                console.log("Flow status updated successfully");
            }

        }catch (e){
            console.error(e.message);
        }
    })
})

toggleSwitches.forEach(function (checkbox) {
    const isActive = checkbox.checked;
    const switchLabel = checkbox.closest(".switch");

    changeSwitchColor(isActive, switchLabel)
})



function changeSwitchColor(isActive, switchLabel){
    if(isActive){
        switchLabel.style.backgroundColor = "#5aef39";
    }else{
        switchLabel.style.backgroundColor = "#f84040";
    }
}
