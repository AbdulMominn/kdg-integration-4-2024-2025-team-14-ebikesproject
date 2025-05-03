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


$(document).ready(function () {
    $('.assign-button').on('click', function () {
        const techId = $(this).data('techid');
        $('#techIdHiddenInput').val(techId); // For assign form

        $.ajax({
            url: '/admin/techbenches',
            type: 'GET',
            data: { techId: techId },
            success: function (benches) {
                const tbody = $('#benchTableBody');
                tbody.empty();

                if (benches.length === 0) {
                    tbody.append('<tr><td colspan="3">No test benches assigned.</td></tr>');
                } else {
                    benches.forEach(bench => {
                        tbody.append(`
                            <tr>
                                <td>${bench.id}</td>
                                <td>${bench.location}</td>
                                <td>
                                    <button class="btn btn-sm btn-danger remove-bench-btn" data-benchid="${bench.id}">Remove</button>
                                </td>
                            </tr>
                        `);
                    });
                }
            },
            error: function () {
                alert('Failed to load benches');
            }
        });
    });

    // Handle remove click
    $(document).on('click', '.remove-bench-btn', function () {
        const benchId = $(this).data('benchid');
        const row = $(this).closest('tr');

        $.ajax({
            url: '/admin/removeOwnedBench',
            type: 'DELETE',
            data: { benchId: benchId },
            success: function () {
                row.remove();
            },
            error: function () {
                alert('Failed to remove bench');
            }
        });
    });
});
