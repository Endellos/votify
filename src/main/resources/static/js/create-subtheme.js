const newSubthemeButton = document.querySelector(".add-subtheme-button");
const subthemeContainer = document.querySelector(".subthemes-container");
newSubthemeButton.addEventListener("click", () => {
    let subthemeTitle = document.querySelector(".subtheme-title").value;
    let subthemeDescription = document.querySelector(".subtheme-description").value;
    let subthemeBody = {
        title: subthemeTitle,
        description: subthemeDescription
    }
    postSubtheme(subthemeBody)

});

function addItem(title){
    let html =
        "<div class='subtheme-item'>" +
        `<span class='subtheme-item-name'>${title}</span>` +
        "</div>";

    subthemeContainer.innerHTML += html;
    subthemeTitle.value = "";
    subthemeDescription.value = "";
}

const projectId = window.location.href.split('/')[3];
console.log(projectId)

const postSubtheme = async (subthemeData) => {
    try{
        const response = await fetch(`/api/${projectId}/subtheme`,{
            headers:{
                "Content-Type": "application/json",
                "Accept": "application/json"
            },
            method: "POST",
            body: JSON.stringify(subthemeData)
        });

        if (response.status === 201){
            const responseBody = await response.json();
            title = responseBody.name;
            addItem(title);
        }
        else{
            throw new Error("Failed to retrieve subthemes");
        }
    }
    catch (e){
        console.error(e.message);
        return [];
    }
}

const addFlowsButton = document.querySelector(".add-flow-button");

addFlowsButton.addEventListener("click", () => {
    window.location.href= `http://localhost:8080/${projectId}/create-flows`;
})

