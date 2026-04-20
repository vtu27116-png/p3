document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("jobFilterForm");
    if (!form) {
        return;
    }

    ["locationFilter", "categoryFilter", "experienceFilter"].forEach((id) => {
        const input = document.getElementById(id);
        if (input) {
            input.addEventListener("change", () => form.submit());
        }
    });
});
