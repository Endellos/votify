const flows = document.querySelectorAll(".flow-item");
const up = document.querySelector("#up");
const down = document.querySelector("#down");

let mainIndex = 2;

up.addEventListener("click", () => {
    if (mainIndex > 0) {
        mainIndex--;
        updateFlowSizes();
    }
});

down.addEventListener("click", () => {
    if (mainIndex < flows.length - 1) {
        mainIndex++;
        updateFlowSizes();
    }
});

function updateFlowSizes() {
    flows.forEach((flow, index) => {
        if (index === mainIndex) {
            flow.classList.remove("secondary", "third");
            flow.classList.add("main");
            flow.classList.add("visible");
        } else if (Math.abs(index - mainIndex) === 1) {
            flow.classList.remove("main", "third");
            flow.classList.add("secondary");
            flow.classList.add("visible");
        } else if (Math.abs(index - mainIndex) === 2){
            flow.classList.remove("main", "secondary");
            flow.classList.add("third");
            flow.classList.add("visible");
        } else {
            flow.classList.add("unvisible");
        }
    });
}