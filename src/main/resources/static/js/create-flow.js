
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
let flowCount = 0; // To keep track of the number of flows

newFlowButton.addEventListener("click", () => {
    // Increment the flowCount
    flowCount++;

    // Generate HTML for the flow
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
                    "<select class='flow-type'>" +
                       "<option class='flow-option' value=\"\" disabled selected>Select your option</option>" +
                        "<option class='flow-option' value='Linear'>Linear</option>" +
                        "<option class='flow-option' value='Circular'>Circular</option>" +
                    "</select>" +
                    "<button class='edit'>Add questions</button>" +
                "</div>" +
            "</div>" +
        "</div>";

    // Append the HTML content to the flowContainer
    flowContainer.innerHTML += html;
});
