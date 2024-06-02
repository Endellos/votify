import {csrfToken, csrfHeaderName} from "../util/csrf";
const newSubthemeButton = document.querySelector(".add-subtheme-button");
const subthemeContainer = document.querySelector(".subthemes-container");
const projectId = window.location.href.split('/')[3];

function addItem(title){
    let html =
        "<div class='subtheme-item'>" +
            `<span class='subtheme-item-name'>${title}</span>` +
        "</div>";

    subthemeContainer.innerHTML += html;

}


const postSubtheme = async (subthemeData) => {
    try{
        const response = await fetch(`/api/${projectId}/subtheme`,{
            headers:{
                "Content-Type": "application/json",
                "Accept": "application/json",
                [csrfHeaderName]: csrfToken
            },
            method: "POST",
            body: JSON.stringify(subthemeData)
        });

        if (response.status === 201){
            const responseBody = await response.json();
            let title = responseBody.name;
            addItem(title);
        }
        else{
            throw new Error("Failed to retrieve subthemes");
        }
    }
    catch (e){
        console.error(e.message);
    }
}

newSubthemeButton.addEventListener("click", () => {
    let subthemeTitle = document.querySelector(".subtheme-title");
    let subthemeDescription = document.querySelector(".subtheme-description");
    let subthemeTitleValue = subthemeTitle.value;
    let subthemeDescriptionValue = subthemeDescription.value;
    let subthemeBody = {
        title: subthemeTitleValue,
        description: subthemeDescriptionValue
    };

    postSubtheme(subthemeBody);
    subthemeTitle.value = "";
    subthemeDescription.value = "";
});
const addFlowsButton = document.querySelector(".add-flow-button");

addFlowsButton.addEventListener("click", () => {
    window.location.href= `/${projectId}/create-flows`;
})

