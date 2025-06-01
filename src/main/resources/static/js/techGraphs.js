$(document).ready(function () {
    console.log("DOM loaded");

    // When a customer is selected → load bikes
    $('#CustomerOptions').on('change', function () {
        const customerId = $(this).val();
        console.log("Selected customer ID:", customerId);

        if (!customerId) return;

        $.ajax({
            url: `/technician/userbikes?userId=${customerId}`,
            method: 'GET',
            success: function (bikes) {
                const $bikeSelect = $('#BikeOptions');
                $bikeSelect.empty();

                if (!bikes.length) {
                    $bikeSelect.append('<option disabled selected>No bikes available</option>');
                    return;
                }

                $bikeSelect.append('<option disabled selected>Select a bike</option>');
                bikes.forEach(bike => {
                    $bikeSelect.append(`<option value="${bike.chassisNumber}">${bike.chassisNumber}</option>`);
                });

                // Clear tests
                $('#TestOptions').empty().append('<option disabled selected>Select a bike first</option>');
            },
            error: function () {
                alert("Failed to load bikes");
            }
        });
    });

    // When a bike is selected → load test IDs
    $('#BikeOptions').on('change', function () {
        const chassisNumber = $(this).val();
        console.log("Selected chassisNumber:", chassisNumber);

        if (!chassisNumber) return;

        $.ajax({
            url: `/technician/chassisnumber?chassisNumber=${chassisNumber}`,
            method: 'GET',
            success: function (tests) {
                const $testSelect = $('#TestOptions');
                $testSelect.empty();

                if (!tests.length) {
                    $testSelect.append('<option disabled selected>No tests available</option>');
                    return;
                }

                $testSelect.append('<option disabled selected>Select a test</option>');
                tests.forEach(test => {
                    $testSelect.append(`<option value="${test.id}">${test.id}</option>`);
                });
            },
            error: function () {
                alert("Failed to load tests");
            }
        });
    });

    // When a test is selected → load the chart
    $('#TestOptions').on('change', function () {
        const testId = $(this).val();
        console.log("Selected test ID:", testId);
        if (testId) {
            loadChart(testId); // This function should already be defined in your Chart.js code
        }
    });
});
