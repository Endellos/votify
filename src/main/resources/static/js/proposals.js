document.addEventListener("DOMContentLoaded", () => {
    const cards = document.querySelectorAll(".proposal-card");
    const modal = document.getElementById("modal-card");
    const modalBody = document.getElementById("modal-body");
    const closeBtn = document.getElementById("close-btn");

    cards.forEach(card => {
        card.addEventListener("click", () => {
            const proposalId = card.getAttribute("data-proposal-id");
            // Fetch the proposal details using proposalId or directly set the content here
            modalBody.innerHTML = card.innerHTML; // Placeholder: use actual content fetching logic
            modal.classList.add("active");
        });
    });

    closeBtn.addEventListener("click", () => {
        modal.classList.remove("active");
    });

    window.addEventListener("click", (e) => {
        if (e.target === modal) {
            modal.classList.remove("active");
        }
    });
});