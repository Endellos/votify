import * as THREE from 'https://cdn.skypack.dev/three@0.136.0';
import {RGBELoader} from 'https://cdn.skypack.dev/three@0.136.0/examples/jsm/loaders/RGBELoader.js';
import {EffectComposer} from 'https://cdn.skypack.dev/three@0.136.0/examples/jsm/postprocessing/EffectComposer.js';
import {RenderPass} from 'https://cdn.skypack.dev/three@0.136.0/examples/jsm/postprocessing/RenderPass.js';
import {AfterimagePass} from 'https://cdn.skypack.dev/three@0.136.0/examples/jsm/postprocessing/AfterimagePass.js';
import {UnrealBloomPass} from 'https://cdn.skypack.dev/three@0.136.0/examples/jsm/postprocessing/UnrealBloomPass.js';
import {FBXLoader} from 'https://cdn.skypack.dev/three@0.136.0/examples/jsm/loaders/FBXLoader.js';
import TWEEN from 'https://cdn.skypack.dev/@tweenjs/tween.js';


import {
    getAllQuestionsByFlow,
    answerSimpleQuestion,
    answerQuestionWithChoices,
    stopSession,
    startSession, skipQuestion
} from './questionnaire-functions.js'

const flowId = window.location.href.match(/\/flow\/(\d+)/)[1];
const installationId = window.location.href.match(/\/installation\/(\d+)/)[1];
let questionIndex = 0;


let composer;
let body_01_mixer, eyes_01_mixer;
const clock = new THREE.Clock();
let activityFlag = false;

var renderer = new THREE.WebGLRenderer({canvas: document.getElementById('canvas'), antialias: true});
renderer.setClearColor(0x11151c);
renderer.setPixelRatio(window.devicePixelRatio);
renderer.setSize(window.innerWidth, window.innerHeight);

var scene = new THREE.Scene();

let hdrEquirect = new RGBELoader()
    .setPath('/assets/')
    .load('gradient_min_01.hdr', function () {
        hdrEquirect.mapping = THREE.EquirectangularReflectionMapping;
    });
scene.environment = hdrEquirect;

var camera = new THREE.PerspectiveCamera(45, window.innerWidth / window.innerHeight, 0.1, 1000);
camera.position.z = 20;
camera.position.y = 40;

var blob_mat = new THREE.MeshPhysicalMaterial({
    color: 0xffffff,
    roughness: 0.3,
    metalness: 0,
    envMap: hdrEquirect,
    envMapIntensity: 0.5
});

var uni_mat = new THREE.MeshPhysicalMaterial({
    envMap: hdrEquirect,
    envMapIntensity: 0,
    emissive: 0x11151c
});

var scale = 0.03;

const loader = new FBXLoader();
loader.setPath('/assets/');
const body_01 = await loader.loadAsync('body_03.fbx');
body_01_mixer = new THREE.AnimationMixer(body_01);
const body_01_action = body_01_mixer.clipAction(body_01.animations[0]);
body_01_action.play();

body_01.traverse(function (child) {
    if (child.isMesh) {
        child.material = blob_mat;
    }
});

body_01.position.set(0, -5, 0);
body_01.scale.setScalar(scale);
scene.add(body_01);

const eyes_01 = await loader.loadAsync('eyes_03.fbx');
eyes_01_mixer = new THREE.AnimationMixer(eyes_01);
const eyes_01_action = eyes_01_mixer.clipAction(eyes_01.animations[0]);
eyes_01_action.play();

eyes_01.traverse(function (child) {
    if (child.isMesh) {
        child.material = uni_mat;
    }
});

eyes_01.position.set(0, -5, 0);
eyes_01.scale.setScalar(scale);
scene.add(eyes_01);

scene.fog = new THREE.FogExp2(0x11151c, 0.005);

const renderScene = new RenderPass(scene, camera);
const afterimagePass = new AfterimagePass();
afterimagePass.uniforms['damp'].value = 0.85;

const bloomparams = {
    bloomStrength: 1.35,
    bloomThreshold: 0.1,
    bloomRadius: 1,
};

const bloomPass = new UnrealBloomPass(new THREE.Vector2(window.innerWidth, window.innerHeight));
bloomPass.threshold = bloomparams.bloomThreshold;
bloomPass.strength = bloomparams.bloomStrength;
bloomPass.radius = bloomparams.bloomRadius;

composer = new EffectComposer(renderer);
composer.addPass(renderScene);
composer.addPass(afterimagePass);
composer.addPass(bloomPass);

window.addEventListener('resize', onWindowResize);

let theta1 = 0;
let theta2 = 0;
let theta3 = 0;


let questions;

async function retrieveAllQuestions() {
    try {
        questions = await getAllQuestionsByFlow(flowId);
    } catch (error) {
        console.error(error.message);
    }
}

retrieveAllQuestions();


function onWindowResize() {
    camera.aspect = window.innerWidth / window.innerHeight;
    camera.updateProjectionMatrix();
    renderer.setSize(window.innerWidth, window.innerHeight);
}

let isQuestionTextVisible = false;
let startTime;
let stopwatchInterval;
let elapsedPausedTime = 0;

function startStopwatch() {
    if (!stopwatchInterval) {
        startTime = new Date().getTime() - elapsedPausedTime;
        stopwatchInterval = setInterval(updateStopwatch, 1000);
    }
}

function stopStopwatch() {
    clearInterval(stopwatchInterval);
    elapsedPausedTime = new Date().getTime() - startTime;
    stopwatchInterval = null;
}

function resetStopwatch() {
    stopStopwatch();
    elapsedPausedTime = 0;
}

async function updateStopwatch() {
    let currentTime = new Date().getTime();
    let elapsedTime = currentTime - startTime;
    let seconds = Math.floor(elapsedTime / 1000) % 60;
    let minutes = Math.floor(elapsedTime / 1000 / 60) % 60;
    if (seconds === 10 && minutes === 0) {
        await stopSession(installationId);
        document.querySelector(".question-container").remove();
        displayQuestion(questions[questionIndex], questionIndex);
        resetStopwatch();
        activityFlag = false;
    }
}

const changeFlowButton = document.querySelector(".change-flow-button");
changeFlowButton.addEventListener('click', () => {
    window.location.href = `/installation/${installationId}`;
});

const button = document.createElement('button');
button.classList.add('question-button');
button.textContent = 'Click me!';
button.addEventListener('click', () => {
    const music = document.getElementById('music');
    button.style.display = 'none';
    displayQuestion(questions[0], 0);
});

function displayEmail(container){


        const emailContainer = document.createElement('div');
        emailContainer.classList.add('question-container');

        const emailText = document.createElement('div');
        emailText.classList.add('question-text');
        emailText.textContent = 'Enter your email:';

        const emailInput = document.createElement('input');
        emailInput.classList.add('question-answer');
        emailInput.setAttribute('type', 'email');

        emailContainer.appendChild(emailText);
        emailContainer.appendChild(emailInput);

        const button_area = document.createElement('div');
        button_area.classList.add('button-area');

        const submitButton = document.createElement('button');
        submitButton.classList.add('answer-button');
        submitButton.textContent = 'Submit';

        submitButton.addEventListener('click', async () => {
            const email = emailInput.value.trim();
            if (email) {

                console.log('Submitted email:', email);
                displayQuestion(questions[0], 0);

            } else {
                // Display error message if email is not provided
                const errorMessage = document.createElement('div');
                errorMessage.classList.add('error-message');
                errorMessage.textContent = 'Please enter your email.';
                emailContainer.appendChild(errorMessage);
                // Set a timeout to remove the error message after 2 seconds
                setTimeout(() => {
                    errorMessage.remove();
                }, 2000);
            }
        });

        button_area.appendChild(submitButton);
        emailContainer.appendChild(button_area);

        document.body.appendChild(emailContainer);
}

function displayQuestion(questionObj, index) {
    questionIndex = index;
    const container = document.createElement('div');
    container.classList.add('question-container');

    const text = document.createElement('div');
    text.classList.add('question-text');
    text.textContent = questionObj.type;
    const description = document.createElement('div');
    description.textContent = questionObj.description;
    description.classList.add('question-description');
    container.appendChild(text);
    container.appendChild(description);

    if (questionObj.type === 'Open') {
        const answer = document.createElement('textarea');
        answer.classList.add('question-answer');
        container.appendChild(answer);
    } else if (questionObj.type === 'Single Choice') {
        const choiceContainer = document.createElement('ul');
        choiceContainer.classList.add('single-choice-container');
        questionObj.choices.forEach(choice => {
            const choiceItem = document.createElement('li');
            choiceItem.classList.add('choice-item');
            choiceItem.setAttribute('id', choice.id)

            const choiceInput = document.createElement('input');
            choiceInput.type = 'radio';
            choiceInput.name = 'option';
            choiceInput.value = choice.value;

            const choiceText = document.createElement('label');
            choiceText.classList.add('choice-text');
            choiceText.textContent = choice.value;

            choiceItem.appendChild(choiceInput);
            choiceItem.appendChild(choiceText);

            choiceContainer.appendChild(choiceItem);
        });
        container.appendChild(choiceContainer);
    } else if (questionObj.type === 'Multiple Choice') {
        const choiceContainer = document.createElement('ul');
        choiceContainer.classList.add('multiple-choice-container');
        questionObj.choices.forEach(choice => {
            const choiceItem = document.createElement('li');
            choiceItem.classList.add('choice-item');
            choiceItem.setAttribute('id', choice.id)

            const choiceInput = document.createElement('input');
            choiceInput.type = 'checkbox';
            choiceInput.name = 'option';
            choiceInput.value = choice.value;

            const choiceText = document.createElement('label');
            choiceText.classList.add('choice-text');
            choiceText.textContent = choice.value;

            choiceItem.appendChild(choiceInput);
            choiceItem.appendChild(choiceText);

            choiceContainer.appendChild(choiceItem);
        });
        container.appendChild(choiceContainer);
    } else if (questionObj.type === 'Scale') {
        const scaleInput = document.createElement('input');
        scaleInput.setAttribute('type', 'range');
        scaleInput.setAttribute('min', '0');
        scaleInput.setAttribute('max', '10');
        scaleInput.classList.add('scale-input');
        container.appendChild(scaleInput);
    } else if (questionObj.type === 'YesNo') {
        const yesnoContainer = document.createElement('ul');
        yesnoContainer.classList.add('yesno-choice-container');

        const yesItem = document.createElement('li');
        const yesRadio = document.createElement('input');
        yesRadio.type = 'radio';
        yesRadio.name = 'yesno-option';
        yesRadio.value = 'Yes';
        yesRadio.id = 'yes-option';
        yesItem.classList.add('choice-item');

        const yesLabel = document.createElement('label');
        yesLabel.textContent = 'Yes';
        yesLabel.setAttribute('for', 'yes-option');
        yesLabel.classList.add('choice-text');
        yesItem.appendChild(yesRadio);
        yesItem.appendChild(yesLabel);

        const noItem = document.createElement('li');
        const noRadio = document.createElement('input');
        noRadio.type = 'radio';
        noRadio.name = 'yesno-option';
        noRadio.value = 'No';
        noRadio.id = 'no-option';
        noItem.classList.add('choice-item')
        const noLabel = document.createElement('label');
        noLabel.textContent = 'No';
        noLabel.setAttribute('for', 'no-option');
        noLabel.classList.add('choice-text');
        noItem.appendChild(noRadio);
        noItem.appendChild(noLabel);

        yesnoContainer.appendChild(yesItem);
        yesnoContainer.appendChild(noItem);

        container.appendChild(yesnoContainer);
    }

    let pauseButton = 0;
    let image = document.getElementById("container-image");

    document.querySelector('.pause-container').addEventListener('click', () => {
        if (pauseButton === 0) {
            resetStopwatch();
            answerButton.disabled = true;
            answerButton.style.background = 'linear-gradient(107.93deg, rgba(227, 227, 227, 0.35) 2.63%, rgba(241, 241, 241, 0.4) 101.05%)';
            pauseButton = 1;
            image.src = "/assets/container_play.svg";
        } else {
            startStopwatch();
            answerButton.disabled = false;
            answerButton.style.background = 'linear-gradient(107.93deg, rgb(255, 89, 89) 2.63%, rgb(253, 133, 67) 99.97%)';
            pauseButton = 0;
            image.src = "/assets/container.svg";
        }
    });

    const button_area = document.createElement('div');
    button_area.classList.add('button-area');

    const answerButton = document.createElement('button');
    answerButton.classList.add('answer-button');
    answerButton.textContent = 'Submit';

    const skipButton = document.createElement('button');
    skipButton.classList.add('skip-button')
    skipButton.textContent = 'Skip'

    answerButton.addEventListener('click', async () => {
        if (!activityFlag) {
            await startSession(installationId, flowId);
        }
        activityFlag = true;
        resetStopwatch();
        startStopwatch();
        let requestSuccessful = true;

        if (questionObj.type === 'Open' || questionObj.type === 'Scale' || questionObj.type === 'YesNo') {
            const answer = container.querySelector('.question-answer')?.value
                || container.querySelector('.scale-input')?.value
                || container.querySelector('.yesno-choice-container input:checked')?.value;
            const requestObj = {
                questionId: questionObj.id,
                answer: answer,
                questionType: questionObj.type
            }

            try {
                await answerSimpleQuestion(requestObj);
            } catch (e) {
                console.error('Error during request:', e);
                requestSuccessful = false;
            }


        } else if (questionObj.type === 'Multiple Choice' || questionObj.type === 'Single Choice') {

            const selectedChoices = Array.from(container.querySelectorAll('.choice-item input:checked')).map(input => {
                return {
                    id: input.closest('.choice-item').id,
                }
            });

            const requestObj = {
                questionId: questionObj.id,
                choices: selectedChoices,
                type: questionObj.type
            }

            try {
                await answerQuestionWithChoices(requestObj);
                console.log("True")
            } catch (e) {

                console.error('Error during request:', e);
                requestSuccessful = false;
            }
        }


        if (requestSuccessful) {
            index++;
            if (questions.length !== index) {
                container.remove();
                displayQuestion(questions[index], index);
            } else {
                container.remove();
                displayEmail();
            }
        } else {
            // Display error message to the user
            const errorMessage = document.createElement('div');
            errorMessage.classList.add('error-message');
            errorMessage.textContent = 'There was an error submitting your answer. Please try again.';
            container.appendChild(errorMessage);
            // Set a timeout to remove the error message after 2 seconds
            setTimeout(() => {
                errorMessage.remove();
            }, 2000);
        }

    });


    skipButton.addEventListener('click', async () => {
        if (!activityFlag) {
            await startSession(installationId, flowId);
        }
        activityFlag = true;
        resetStopwatch();
        startStopwatch();
        let requestSuccessful = true;

        try {
            await skipQuestion(questionObj.id);

        } catch (e) {

            console.error('Error during request:', e);
            requestSuccessful = false;
        }

        if (requestSuccessful) {
            index++;
            if (questions.length - 1 !== index) {
                container.remove();
                displayQuestion(questions[index], index);
            } else {
                container.remove();
                displayQuestion(questions[0], 0);
            }
        } else {
            // Display error message to the user
            const errorMessage = document.createElement('div');
            errorMessage.classList.add('error-message');
            errorMessage.textContent = 'There was an error submitting your answer. Please try again.';
            container.appendChild(errorMessage);
            setTimeout(() => {
                errorMessage.remove();
            }, 2000);
        }

    });


    isQuestionTextVisible = false;
    onClickEvent();
    button_area.appendChild(skipButton);
    button_area.appendChild(answerButton);
    container.appendChild(button_area);

    document.body.appendChild(container);

    setTimeout(() => {
        if (!activityFlag) {
            if (questions.length - 1 !== index) {
                container.remove()
                displayQuestion(questions[index + 1], index + 1);
            } else {
                container.remove()
                displayQuestion(questions[0], 0);
            }
        }
    }, 10000);

}

document.body.appendChild(button);

document.body.addEventListener('click', onClickEvent);

function onClickEvent(event) {
    if (isQuestionTextVisible) {
        return;
    }

    theta1 += 0.5;

    const newX = -Math.sin(theta1 + 1) * (45 + theta2);
    const newZ = -Math.cos(theta1 + 1) * (45 + theta2);
    const newY = 20 * Math.cos(theta1 + 1) + 20 + (theta3);

    new TWEEN.Tween(camera.position)
        .to({x: newX, y: newY, z: newZ})
        .easing(TWEEN.Easing.Quadratic.InOut)
        .start();

    const lookAtPosition = new THREE.Vector3(0, 5, 0);

    new TWEEN.Tween(camera.position)
        .to({x: lookAtPosition.x, y: lookAtPosition.y, z: lookAtPosition.z})
        .easing(TWEEN.Easing.Quadratic.InOut)
        .onUpdate(() => {
            camera.lookAt(lookAtPosition);
            composer.render();
        })
        .start();
    isQuestionTextVisible = true;
}

const observer = new MutationObserver((mutations) => {
    mutations.forEach((mutation) => {
        if (mutation.type === 'childList') {
            mutation.addedNodes.forEach((node) => {
                if (node.classList && node.classList.contains('question-text')) {
                    isQuestionTextVisible = true;
                }
            });
            mutation.removedNodes.forEach((node) => {
                if (node.classList && node.classList.contains('question-text')) {
                    isQuestionTextVisible = false;
                }
            });
        }
    });
});

observer.observe(document.body, {childList: true});

var update = function () {
    theta1 += 0.005 + (window.pageYOffset * 0.0000025);
    camera.position.x = -Math.sin(theta1 + 1) * (45 + theta2);
    camera.position.z = -Math.cos(theta1 + 1) * (45 + theta2);
    camera.position.y = 20 * Math.cos(theta1 + 1) + 20 + (theta3);
    camera.lookAt(0, 5, 0);
}

function animate() {
    const delta = clock.getDelta();
    if (body_01_mixer) body_01_mixer.update(delta / 2);
    if (eyes_01_mixer) eyes_01_mixer.update(delta / 2);
    update();
    composer.render();
    TWEEN.update();
    requestAnimationFrame(animate);
}

requestAnimationFrame(animate);
