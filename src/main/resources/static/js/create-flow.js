
// const getSubthemes = async () => {
//     try {
//         const response = await fetch("/api/subthemes", {
//             headers: {
//                 "Content-Type": "application/json",
//                 "Accept": "application/json"
//             }
//         });
//
//         if (response.status === 200) {
//             const subthemes = await response.json();
//             console.log("Subthemes were successfully retrieved");
//
//             const titles = subthemes.map(subtheme => subtheme.title);
//
//             return titles;
//         } else {
//             throw new Error("Failed to retrieve subthemes");
//         }
//     } catch (e) {
//         console.error(e.message);
//         return [];
//     }
// };
// const subthemes = getSubthemes();

const newFlowButton = document.querySelector(".new-flow");
const subthemes = ["First", "Second", "Third", "Fourth", "Fifth", "Sixth"];
const flowContainer = document.querySelector(".flows-container");
let flowCount = 0;
let flowId;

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
                    `<a class='edit'>Add questions</a>` +
                "</div>" +
            "</div>" +
        "</div>";


    flowContainer.innerHTML += html;
});

async function createFlow(flow){
        const selectedSubtheme = flow.querySelector(".subthemes-options").value;
        const selectedFlowType = flow.querySelector(".flow-type").value;

        const responseBody = {
            subtheme: selectedSubtheme,
            flowType: selectedFlowType
        }

        console.log(responseBody)

        try {
            const response = await fetch("/api/flows", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Accept": "application/json"
                },
                body: JSON.stringify(responseBody)
            });

            if (response.status === 201) {
                console.log("Flow created successfully");
                const responseData = await response.json();
                flowId = responseData.flowId;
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

document.addEventListener("click", event => {
    if (event.target.classList.contains("edit")) {
        const flowItem = event.target.closest(".flow-item");
        createFlow(flowItem); // Call createFlow function when "Add questions" button is clicked

        window.location.href = `http://localhost:8080/${flowId}/add-questions`;
    }
});