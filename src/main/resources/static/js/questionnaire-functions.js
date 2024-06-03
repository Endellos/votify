import {csrfHeaderName, csrfToken} from "./csrf.js";

export async function getAllQuestionsByFlow(flowId) {
    try {
        const response = await fetch(`/api/${flowId}/questions`);
        if (!response.ok) {
            throw new Error('Failed to fetch questions');
        }
        const data = await response.json();
        const questions = data.map(question => {
            const choices = question.possibleChoices ?
                question.possibleChoices.map(choice => ({
                    id: choice.id,
                    value: choice.value
                })) :
                [];
            return {
                id: question.id,
                type: question.flag,
                description: question.questionContent,
                choices: choices
            };
        });
        console.log(questions)
        return questions;
    } catch (e) {
        console.error(e.message);
        throw e;
    }
}


export async function answerSimpleQuestion(answerObj) {
    try {

        if (answerObj.answer === 'Yes'){
            answerObj.answer = true;
        }
        else if(answerObj.answer === 'No'){
            answerObj.answer = false;
        }
        const requestObj = {
            questionId: answerObj.questionId,
            answer: answerObj.answer
        };

        console.log(requestObj)


        const response = await fetch(`/api/answers/create/${answerObj.questionType.toLowerCase()}`, {
            headers: {
                "Content-Type": "application/json",
                    [csrfHeaderName]: csrfToken
            },
            method: "POST",
            body: JSON.stringify(requestObj)
        });

        if (response.status === 200) {
            console.log("Answer has been saved successfully")
        } else {
            throw new Error('Failed to submit answer');
        }
    } catch (e) {
        console.error(e.message);
        throw e; // Rethrow the error for handling elsewhere
    }
}

export async function answerQuestionWithChoices(choicesObj) {
    try {
        let requestObj;
        let questionType;


        if (choicesObj.type === 'Multiple Choice') {
            requestObj = {
                questionId: choicesObj.questionId,
                selectedChoicesIds: choicesObj.choices.map(choice => parseInt(choice.id, 10))
            };
            questionType = "multiple-choice";
        } else {
            const selectedChoiceId = parseInt(choicesObj.choices[0].id, 10);

            requestObj = {
                questionId: choicesObj.questionId,
                selectedChoicesId: selectedChoiceId
            };

            questionType = "single-choice";
        }

        console.log(requestObj);


        const response = await fetch(`/api/answers/create/${questionType}`, {
            headers: {
                "Content-Type": "application/json",
                [csrfHeaderName]: csrfToken
            },
            method: "POST",
            body: JSON.stringify(requestObj)
        });

        if (response.status === 200) {
            console.log("Answer has been saved successfully");
        }
        else {
            throw new Error('Failed to submit answer');
        }
    } catch (e) {
        // console.error(e.message);
        throw e;
    }
}



export async function startSession(installationId, flowId) {
    try {
        const requestBody = {
            installationId: installationId,
            flowId: flowId
        }


        const response = await fetch(`/api/interaction-session/start`, {
            headers: {
                "Content-Type": "application/json",
                "Accept": "application/json",
                [csrfHeaderName]: csrfToken
            },
            method: "POST",
            body: JSON.stringify(requestBody)
        })

        if (response.status === 200) {
            console.log("Session has been started")
        } else {
            throw new Error("Could not start session")
        }

    } catch (e) {

    }
}

export async function stopSession(installationId) {
    try {

        const response = await fetch('/api/interaction-session/end', {
            headers: {
                "Content-Type": "application/json",
                [csrfHeaderName]: csrfToken
            },
            method: "POST",
            body: JSON.stringify(installationId)
        });


        if (response.status === 200) {
            console.log("Session has been stopped successfully")
        } else {
            throw new Error('Failed to stop session');
        }


    } catch (e) {
        console.error(e.message);
    }
}

export async function skipQuestion(questionId) {
    try {
        const response = await fetch(`/api/answers/skip/${questionId}`, {
            headers: {
                "Content-Type": "application/json",
                [csrfHeaderName]: csrfToken

            },
            method: "POST"
        });

        if (response.status === 200) {
            console.log("Question has been skipped successfully");
        } else {
            throw new Error('Failed to skip question');
        }
    } catch (e) {
        console.error(e.message);
        throw e;
    }
}

export async function answerEmail(answerObj){
    try {

        const requestObj = {
            subscribeToNewsletter: true,
            email: answerObj.email,
            flowId: answerObj.flowId
        };

        console.log(requestObj)

        const response = await fetch(`/api/proposals/contact-info`, {
            headers: {
                "Content-Type": "application/json",
                    [csrfHeaderName]: csrfToken
            },
            method: "POST",
            body: JSON.stringify(requestObj)
        });

        if (response.status === 200) {
            console.log("Answer has been saved successfully")
        } else {
            throw new Error('Failed to submit answer');
        }
    } catch (e) {
        console.error(e.message);
        throw e;
    }
}
