document.addEventListener("DOMContentLoaded", function() {
    // Function to get the question ID from the URL path
    function getQuestionIdFromUrl() {
        const pathSegments = window.location.pathname.split('/');
        return pathSegments[2]; // Assuming the ID is the third segment

    }

    // Function to fetch question details
    async function fetchQuestionDetails(questionId) {
        try {
            const response = await fetch(`/api/questions/${questionId}`);
            if (!response.ok) {
                throw new Error('Network response was not ok');
            }
            const questionData = await response.json();
            console.log('Question details:', questionData);
            displayQuestionDetails(questionData);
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
            return await response.json();
        } catch (error) {
            console.error('Error fetching answers:', error);
            return null;
        }
    }

    // Function to display question details
    function displayQuestionDetails(questionData) {
        const questionContent = document.getElementById('question-content');

        // Clear previous content
        questionContent.innerHTML = '';

        // Display question details
        const questionText = document.createElement('p');
        questionText.innerText = `Question: ${questionData.text}`;
        questionContent.appendChild(questionText);

        // Display possible choices if available
        if (questionData.possibleChoices) {
            const choicesList = document.createElement('ul');
            questionData.possibleChoices.forEach(choice => {
                const choiceItem = document.createElement('li');
                choiceItem.innerText = choice.text;
                choicesList.appendChild(choiceItem);
            });
            questionContent.appendChild(choicesList);
        }

        // Display answers if available
        if (questionData.answers) {
            const answersList = document.createElement('ul');
            questionData.answers.forEach(answer => {
                const answerItem = document.createElement('li');
                answerItem.innerText = answer.text;
                answersList.appendChild(answerItem);
            });
            questionContent.appendChild(answersList);
        }
    }

    // Get the question ID from the URL
    const questionId = getQuestionIdFromUrl();

    // Fetch and display the question details if a question ID is present
    if (questionId) {
        fetchQuestionDetails(questionId);
        fetchAnswersForQuestionId(questionId).then(answers => {
            if (answers) {
                console.log('Answers:', answers);
            }
        });
    } else {
        document.getElementById('question-content').innerText = 'No question ID found in URL.';
    }
});
