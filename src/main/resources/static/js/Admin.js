window.addEventListener('DOMContentLoaded', () => {
    const hiddenInput = document.getElementById('techIdHiddenInput');
    const buttons = document.querySelectorAll(".assign-button");

    // Loop through each button
    buttons.forEach(button => {
        button.addEventListener('click', () => {
            hiddenInput.value = button.getAttribute('data-techid');
        });
    });

    $(document).ready(function () {
        $('#techbenchTable').DataTable({
            pageLength: 5,
            lengthMenu: [3, 5],
            language: {
                search: "Search technicians:"
            }
        });
    });



});


