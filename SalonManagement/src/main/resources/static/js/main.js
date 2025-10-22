// main.js - responsive navbar toggle + small animations
document.addEventListener("DOMContentLoaded", () => {
    const menuToggle = document.querySelector(".menu-toggle");
    const nav = document.querySelector(".main-nav");

    if (menuToggle && nav) {
        menuToggle.addEventListener("click", () => {
            nav.classList.toggle("open");
            menuToggle.classList.toggle("active");
        });
    }

    // close menu on link click (for mobile UX)
    document.querySelectorAll(".main-nav a").forEach(link => {
        link.addEventListener("click", () => {
            nav.classList.remove("open");
            menuToggle.classList.remove("active");
        });
    });
});
