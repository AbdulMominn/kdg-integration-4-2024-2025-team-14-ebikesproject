document.addEventListener('DOMContentLoaded', function () {
    const checkboxes = document.querySelectorAll('.form-check-input');
    const activateBtn = document.getElementById('activateTestBtn');
    const modalElement = document.getElementById('activationModal');

    // ✅ Use the Bootstrap Modal class safely
    const modal = bootstrap.Modal.getOrCreateInstance(modalElement);

    function validateChecklist() {
        const allChecked = Array.from(checkboxes).every(cb => cb.checked);
        activateBtn.style.display = allChecked ? 'inline-block' : 'none';
    }

    checkboxes.forEach(cb => cb.addEventListener('change', validateChecklist));

    activateBtn.addEventListener('click', () => {
        modal.show();
    });
});