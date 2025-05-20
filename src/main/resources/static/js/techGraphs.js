$(document).ready(function () {
    console.log("DOM loaded");

    // Delegated event binding
    $(document).on('change', '#CustomerOptions', function () {
        console.log("Dropdown changed!");
        const customerId = $(this).val();
        console.log("Selected customer ID:", customerId);

        if (!customerId) return;

        $.ajax({
            url: `/technician/userbikes?userId=${customerId}`,
            method: 'GET',
            success: function (bikes) {
                console.log("Bikes received:", bikes);
                const $bikeSelect = $('#BikeOptions');
                $bikeSelect.empty();

                if (bikes.length === 0) {
                    $bikeSelect.append('<option disabled selected>No bikes available</option>');
                    return;
                }

                $bikeSelect.append('<option disabled selected>Select a bike</option>');
                bikes.forEach(bike => {
                    $bikeSelect.append(`<option value="${bike.chassisNumber}">${bike.chassisNumber}</option>`);
                });
            },
            error: function () {
                alert("Failed to load bikes");
            }
        });
    });
});


$(document).ready(function () {
    console.log("DOM loaded");

    // Delegated event binding
    $(document).on('change', '#BikeOptions', function () {
        console.log("Dropdown changed!");
        const chassisNumber = $(this).val();
        console.log("Selected Chassis Number:", chassisNumber);

        if (!chassisNumber) return;

        $.ajax({
            url: `/technician/chassisnumber?chassisNumber=${chassisNumber}`,
            method: 'GET',
            success: function (tests) {
                console.log("Tests received:", tests);
                const $TestSelect = $('#TestOptions');
                $TestSelect.empty();

                if (tests.length === 0) {
                    $TestSelect.append('<option disabled selected>No tests available</option>');
                    return;
                }

                $TestSelect.append('<option disabled selected>Select a Test</option>');
                tests.forEach(test => {
                    $TestSelect.append(`<option value="${test.id}">${test.id}</option>`);
                });
            },
            error: function () {
                alert("Failed to load Tests");
            }
        });
    });
});


