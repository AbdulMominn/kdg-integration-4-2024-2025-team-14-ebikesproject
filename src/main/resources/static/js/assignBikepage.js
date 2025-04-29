window.addEventListener('DOMContentLoaded', () => {
    const hiddenInput = document.getElementById('bikeIdinput');
    const buttons = document.querySelectorAll(".assign-button");

    // Loop through each button
    buttons.forEach(button => {
        button.addEventListener('click', () => {
            hiddenInput.value = button.getAttribute('data-bikeid');
        });
    });




    $(document).ready(function () {
    $('#BikeTable').DataTable({
        pageLength: 6,
        lengthMenu: [3, 6],
        language: {
            search: "Search Bike: "
        }
    });
});

});