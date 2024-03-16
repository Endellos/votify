const newQuestionButton = document.querySelector(".new-question");
const questionContainer = document.querySelector(".questions-container");
let questionCount = 0;
let questionItems = [];


function getFlowIdFromUrl() {
    const url = window.location.href;
    const parts = url.split("/");
    return parseInt(parts[parts.length - 2]);
}
newQuestionButton.addEventListener("click", () => {
    questionCount++;

    let html =
        "<div class='question-item'>" +
            "<div class='settings-container'>" +
            `<span class='question-name'>question ${questionCount}</span>` +
                "<div class='options-container'>" +
                    "<div class='options'></div>" +
                    "<button class='add-option'>add</button>" +
                "</div>" +
                "<div class='type-title'>" +
                    "<select name='type' class='question-type'>" +
                        "<option value='MULTIPLE_CHOICE' class='question-option'>Multiple choice</option>" +
                        "<option value='SINGLE_CHOICE' class='question-option'>Single choice</option>" +
                        "<option value='OPEN' class='question-option'>Open answer</option>" +
                        "<option value='YES_NO' class='question-option'>Yes/no</option>" +
                        "<option value='SCALE' class='question-option'>Scale</option>" +
                    "</select>" +
                "</div>" +
                "<img src='/assets/questionBackground.png' class='backgroundImage'/>" +
            "</div>" +
            "<div class='content-button-container'>" +
                "<input type='text' class='content' placeholder='Content'/>" +
                "<button class='add-question-button'>Add question</button>" +
            "</div>" +
        "</div>";

    questionContainer.innerHTML += html;
    questionItems.push(questionContainer.lastElementChild);

    addEventOnOption(questionItems[questionItems.length - 1]);
});

function addEventOnOption(questionItem) {
    let addOptionButton = questionItem.querySelector(".add-option");
    let options = questionItem.querySelector(".options");

    addOptionButton.addEventListener("click", () => {
        let html = "<div class='option-item'>" +
            "<input class='option-input' placeholder='Add option'/>" +
            "</div>";

        options.innerHTML += html;
    });

    sendQuestion(questionItem); // Call the function to attach event listener for the "Add question" button
}

function sendQuestion(questionItem) {
    const saveButton = questionItem.querySelector(".add-question-button");

    saveButton.addEventListener("click", async () => {
        const options = [];
        const optionInputs = questionItem.querySelectorAll(".option-input");

        optionInputs.forEach(input => {
            const optionValue = input.value.trim();
            if (optionValue !== "") {
                options.push(optionValue);
            }
        });

        const questionType = questionItem.querySelector(".question-type").value;
        const questionContent = questionItem.querySelector(".content").value;
        const questionAddOption = questionItem.querySelector(".add-option");

        const flowId = getFlowIdFromUrl();

        let responseBody = {
            flowId: flowId,
            type: questionType,
            content: questionContent,
            options: options
        }

        saveButton.disabled = true;
        questionAddOption.disabled = true;

        console.log(responseBody);
        try {
            const response = await fetch("/api/questions", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Accept": "application/json"
                },
                body: JSON.stringify(responseBody)
            });

            if (response.status === 201) {
                console.log("Question created successfully");

            } else {
                throw new Error("Failed to create question");
            }
        } catch (error) {
            console.error("Error creating question:", error.message);
        }
    });
}
