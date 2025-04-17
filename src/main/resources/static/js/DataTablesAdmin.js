
$(document).ready(function () {
    $('#RemoveRoleTable').DataTable({
        pageLength: 6,
        lengthMenu: [3, 6],
        language: {
            search: "Search: "
        }
    });
});

$(document).ready(function () {
    $('#AssignRoleTable').DataTable({
        pageLength: 1,
        lengthMenu: [1, 3],
        language: {
            search: "Search: "
        }
    });
});

$(document).ready(function () {
    $('#TestBenchTable').DataTable({
        pageLength: 6,
        lengthMenu: [3, 6],
        language: {
            search: "Search TestBench: "
        }
    });
});
