const newSubthemeButton = document.querySelector(".add-subtheme-button");
const subthemeContainer = document.querySelector(".subthemes-container");
let subthemeCount = 0;

newSubthemeButton.addEventListener("click", () => {

    subthemeCount++;

    let html =
        "<div class='subtheme-item'>" +
        `<span class='subtheme-item-name'>subtheme ${subthemeCount}</span>` +
        "</div>";

    subthemeContainer.innerHTML += html;
});

