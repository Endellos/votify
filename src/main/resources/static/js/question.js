import {csrfToken, csrfHeaderName} from "../util/csrf";
document.addEventListener("DOMContentLoaded", function () {
    function getQuestionIdFromUrl() {
        const pathSegments = window.location.pathname.split('/');
        return pathSegments[2]; // Assuming the ID is the third segment
    }

    async function fetchQuestionDetails(questionId) {
        try {
            const response = await fetch(`/api/questions/${questionId}`);
            if (!response.ok) {
                throw new Error('Network response was not ok');
            }
            const questionData = await response.json();
            console.log('Question details:', questionData);
            await displayQuestionDetails(questionData);
        } catch (error) {
            console.error('Failed to fetch question details:', error);
            document.getElementById('question-content').innerText = 'Failed to load question details.';
        }
    }

    async function fetchAnswersForQuestionId(questionId) {
        try {
            const response = await fetch(`/api/answers/${questionId}`);
            if (!response.ok) {
                throw new Error('Failed to fetch answers');
            }
            answerData = await response.json();
            console.log('Answers:', answerData);
            return await answerData;
        } catch (error) {
            console.error('Error fetching answers:', error);
            return null;
        }
    }

    async function displayQuestionDetails(questionData) {
        const questionContent = document.getElementById('question-content');
        questionContent.innerHTML = '';

        const questionType = document.createElement('p');
        questionType.innerText = `Type: ${questionData.flag}`;
        questionContent.appendChild(questionType);

        const questionText = document.createElement('p');
        questionText.innerText = `Question: ${questionData.questionContent}`;
        questionContent.appendChild(questionText);

        const answers = await fetchAnswersForQuestionId(questionData.id);
        if (answers) {
            const totalShown = answers.length;
            const totalSkipped = answers.filter(answer => answer.skipped).length;
            const skipPercentage = ((totalSkipped / totalShown) * 100).toFixed(2);

            const statsText = document.createElement('p');
            statsText.innerText = `This question was shown ${totalShown} times and skipped ${totalSkipped} times (${skipPercentage}% of the time).`;
            questionContent.appendChild(statsText);

            if (questionData.flag === "Multiple Choice" ) {
                displayMultipleChoiceAnswers(questionData, answers);
            } else if (questionData.flag === "YesNo") {
                displayYesNoAnswers(answers);
            } else if (questionData.flag === "Scale") {
                displayScaleAnswers(answers);
            } else if(questionData.flag === "Single Choice") {
                displaySingleChoiceAnswers(questionData,answers);
            }
            else if (questionData.flag === "Open") {
                displayOpenAnswers(answers);
            }
        }
    }

    function displayOpenAnswers(answers) {
        const validAnswers = answers.filter(answer => !answer.skipped);

        validAnswers.forEach(answer => {
            const answerText = answer.textAnswer;
            const answerElement = document.createElement('p');
            answerElement.style.fontStyle = "italic";
            answerElement.innerText = answerText;
            document.getElementById('question-content').appendChild(answerElement);
        });
    }


    function displaySingleChoiceAnswers(questionData, answers) {
        if (!questionData.possibleChoices) {
            console.error('No possible choices available for this question.');
            return;
        }

        const choiceCounts = {};
        questionData.possibleChoices.forEach(choice => {
            choiceCounts[choice.id] = 0;
        });

        const filteredAnswers = answers.filter(answer => !answer.skipped);

        filteredAnswers.forEach(answer => {
            const selectedChoiceId = answer.selectedChoice.id;
            if (choiceCounts[selectedChoiceId] !== undefined) {
                choiceCounts[selectedChoiceId]++;
            }
        });

        const totalAnswers = filteredAnswers.length;
        const choicesList = document.createElement('ul');

        questionData.possibleChoices.forEach(choice => {
            const choiceCount = choiceCounts[choice.id];
            const choicePercentage = totalAnswers > 0 ? ((choiceCount / totalAnswers) * 100).toFixed(2) : 0;
            const choiceItem = document.createElement('li');
            choiceItem.innerText = `${choice.value}: ${choicePercentage}% (${choiceCount} times)`;
            choicesList.appendChild(choiceItem);
        });

        document.getElementById('question-content').appendChild(choicesList);
    }

    function displayMultipleChoiceAnswers(questionData, answers) {
        const choiceCounts = {};
        questionData.possibleChoices.forEach(choice => {
            choiceCounts[choice.id] = 0;
        });

        const filteredAnswers = answers.filter(answer => !answer.skipped);

        filteredAnswers.forEach(answer => {
            answer.selectedChoices.forEach(choice => {
                if (choiceCounts[choice.id] !== undefined) {
                    choiceCounts[choice.id]++;
                }
            });
        });

        const totalAnswers = filteredAnswers.length;
        const choicesList = document.createElement('ul');

        questionData.possibleChoices.forEach(choice => {
            const choiceCount = choiceCounts[choice.id];
            const choicePercentage = totalAnswers > 0 ? ((choiceCount / totalAnswers) * 100).toFixed(2) : 0;
            const choiceItem = document.createElement('li');
            choiceItem.innerText = `${choice.value}: ${choicePercentage}% (${choiceCount} times)`;
            choicesList.appendChild(choiceItem);
        });

        document.getElementById('question-content').appendChild(choicesList);
    }

    function displayYesNoAnswers(answers) {

            const validAnswers = answers.filter(answer => !answer.skipped);
            const totalValidAnswers = validAnswers.length;

            const trueCount = validAnswers.filter(answer => answer.selectedChoice === true).length;
            const falseCount = validAnswers.filter(answer => answer.selectedChoice === false).length;

            const truePercentage = totalValidAnswers > 0 ? ((trueCount / totalValidAnswers) * 100).toFixed(2) : 0;
            const falsePercentage = totalValidAnswers > 0 ? ((falseCount / totalValidAnswers) * 100).toFixed(2) : 0;

            const answerSummary = document.createElement('p');
            answerSummary.innerText = `True: ${truePercentage}% (${trueCount} times), False: ${falsePercentage}% (${falseCount} times)`;
            document.getElementById('question-content').appendChild(answerSummary);


    }

    function displayScaleAnswers(answers) {
        const validAnswers = answers.filter(answer => !answer.skipped);
        const totalValidAnswers = validAnswers.length;

        // Initialize an array to hold counts for each scale value
        const scaleCounts = Array.from({ length: 11 }, () => 0); // Initialize counts from 0 to 10

        // Count occurrences of each scale value
        validAnswers.forEach(answer => {
            const scaleValue = answer.answer;
            if (scaleValue >= 0 && scaleValue <= 10) {
                scaleCounts[scaleValue]++;
            }
        });

        // Calculate percentages and display times and percentages for each value
        const scaleSummary = document.createElement('ul');
        for (let i = 0; i <= 10; i++) {
            const count = scaleCounts[i];
            const percentage = totalValidAnswers > 0 ? ((count / totalValidAnswers) * 100).toFixed(2) : 0;
            const listItem = document.createElement('li');
            listItem.innerText = `Scale ${i}: ${percentage}% (${count} times)`;
            scaleSummary.appendChild(listItem);
        }
        document.getElementById('question-content').appendChild(scaleSummary);

        // Calculate and display the average scale value
        const totalScale = scaleCounts.reduce((total, count, value) => total + count * value, 0);
        const averageScale = totalValidAnswers > 0 ? (totalScale / totalValidAnswers).toFixed(2) : 0;

        const averageSummary = document.createElement('p');
        averageSummary.innerText = `Average Scale Value: ${averageScale}`;
        document.getElementById('question-content').appendChild(averageSummary);
    }



    const questionId = getQuestionIdFromUrl();
    if (questionId) {
        fetchQuestionDetails(questionId);
    } else {
        document.getElementById('question-content').innerText = 'No question ID found in URL.';
    }
});
