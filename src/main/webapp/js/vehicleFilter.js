const filterButtons = document.querySelectorAll(".deals_tab button");
const filterableCards = document.querySelectorAll(".filterable_cards .deals_card");

// Define filterCards function
const filterCards = e => {
    document.querySelector(".deals_tab .active").classList.remove("active");
    e.target.classList.add("active");

    const selectedCategory = e.target.dataset.name;

    // Iterate over each filterable card
    filterableCards.forEach(card => {
        if (selectedCategory === "all" || card.dataset.category === selectedCategory) {
            card.style.display = "block";
        }

        else {
            card.style.display = "none";
        }
    });
}; 

// Add click event listener to each filter button
filterButtons.forEach(button => button.addEventListener("click", filterCards));

//Initially show all cards
document.addEventListener('DOMContentLoaded', () => {
    filterableCards.forEach(card => {
        card.style.display = "block";
    });
});
