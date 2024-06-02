import {csrfToken, csrfHeaderName} from "../util/csrf";
const projectId = window.location.href.split('/')[3];
let subthemes;
const getSubthemes = async () => {
    try {
        const response = await fetch(`/api/${projectId}/subtheme`, {
            headers: {
                "Content-Type": "application/json",
                "Accept": "application/json"

            }
        });

        if (response.status === 200) {
            console.log(response)
            const subthemeResp = await response.json();
            console.log(subthemeResp)
            subthemes = subthemeResp.map(subtheme => subtheme.name)
            addFlowItem();
            console.log("Subthemes were successfully retrieved");
        } else {
            throw new Error("Failed to retrieve subthemes");
        }
    } catch (e) {
        console.error(e.message);
        return [];
    }
};
getSubthemes();

const newFlowButton = document.querySelector(".new-flow");
const flowContainer = document.querySelector(".flows-container");
let flowCount = 0;
let flowId;

function addFlowItem(){
    newFlowButton.addEventListener("click", () => {
        flowCount++;

        let html =
            "<div class='flow-item'>" +
                `<span class='flow-name'>flow ${flowCount}</span>` +
                "<div class='flow-settings'>" +
                    "<select class='subthemes-options' name='subthemes'>" +
                        "<option value=\"\" disabled selected>Select your option</option>" +
                        subthemes.map(subtheme => {
                            return `<option class="subtheme-option" value='${subtheme}'>${subtheme}</option>`;
                        }).join('') +
                    "</select>"+
                    "<div class='flow-settings-bottom'>" +
                        "<select name='type' class='flow-type'>" +
                            "<option class='flow-option' value=\"\" disabled selected>Select your option</option>" +
                            "<option class='flow-option' value='LINEAR'>Linear</option>" +
                            "<option class='flow-option' value='CIRCULAR'>Circular</option>" +
                        "</select>" +
                        "<input type='text' class='name' placeholder='Name'/>" +
                        `<a class='edit'>Add questions</a>` +
                    "</div>" +
                "</div>" +
            "</div>";


        flowContainer.insertAdjacentHTML("beforeend", html);
    });
}


async function createFlow(flow){
        const selectedSubtheme = flow.querySelector(".subthemes-options").value;
        const selectedFlowType = flow.querySelector(".flow-type").value;
        const flowName = flow.querySelector(".name").value;

        const responseBody = {
            subtheme: selectedSubtheme,
            flowType: selectedFlowType,
            name: flowName
        }

        console.log(responseBody)
        try {
            const response = await fetch(`/api/${projectId}/flows`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Accept": "application/json",
                    [csrfHeaderName]: csrfToken
                },
                body: JSON.stringify(responseBody)
            });

            if (response.status === 201) {
                console.log("Flow created successfully");
                const responseData = await response.json();
                flowId = responseData.id;

            } else {
                throw new Error("Failed to create flow");
            }
        } catch (error) {
            console.error("Error creating flow:", error.message);

        }
}


const createButton = document.querySelector(".create");
createButton.addEventListener("click", () => {
    const flows = document.querySelectorAll(".flow-item");
    flows.forEach(flow => {
        createFlow(flow); // Call createFlow function for each flow
    });
});

document.addEventListener("click", async (event) => {
    if (event.target.classList.contains("edit")) {
        const flowItem = event.target.closest(".flow-item");
        await createFlow(flowItem); // Call createFlow function when "Add questions" button is clicked
        window.location.href = `/${projectId}/${flowId}/add-questions`;
    }
});
