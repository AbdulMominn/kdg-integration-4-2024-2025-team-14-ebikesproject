$(document).ready(function () {
    console.log("DOM loaded");

    // CUSTOMER → BIKES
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

                $('#TestOptions').empty().append('<option disabled selected>Select a bike first</option>');
            },
            error: function () {
                alert("Failed to load bikes");
            }
        });
    });

    // BIKE → TESTS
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

    // TEST → CHART
    $('#TestOptions').on('change', function () {
        const testId = $(this).val();
        console.log("Selected test ID:", testId);

        if (testId) {
            loadChart(testId);
        }
    });

    // Reload chart when checkboxes change
    $('#attributeCheckboxes input[type="checkbox"]').on('change', function () {
        const testId = $('#TestOptions').val();
        if (testId) {
            loadChart(testId);
        }
    });
});

// =============================
// 📊 CHART FUNCTION
// =============================
async function loadChart(testId) {
    try {
        const response = await fetch(`/api/testreports/${testId}/chart`);
        const data = await response.json();

        if (!data.length) {
            alert("No data available for this test.");
            return;
        }

        const labels = data.map(d => new Date(d.timestamp).toLocaleTimeString());

        // Get selected attributes from checkboxes
        const selectedAttributes = [];
        document.querySelectorAll('#attributeCheckboxes input[type="checkbox"]:checked').forEach(cb => {
            selectedAttributes.push(cb.value);
        });

        const datasets = [];
        const yAxes = {};

        selectedAttributes.forEach((attr, index) => {
            const yAxisId = `y${index + 1}`;
            const axisPosition = index % 2 === 0 ? 'left' : 'right';

            datasets.push({
                label: attr,
                data: data.map(d => d[attr]),
                yAxisID: yAxisId,
                borderWidth: 2,
                tension: 0.3
            });

            yAxes[yAxisId] = {
                type: 'linear',
                position: axisPosition,
                title: { display: true, text: attr },
                grid: { drawOnChartArea: false }
            };
        });

        const ctx = document.getElementById("chartCanvas").getContext("2d");

        if (window.testChartInstance) {
            window.testChartInstance.destroy();
        }

        window.testChartInstance = new Chart(ctx, {
            type: 'line',
            data: {
                labels,
                datasets
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                interaction: { mode: 'index', intersect: false },
                stacked: false,
                plugins: {
                    title: {
                        display: true,
                        text: 'Live Test Report Graph (Filtered)'
                    }
                },
                scales: yAxes
            }
        });
    } catch (error) {
        console.error("Chart error:", error);
        alert("Failed to load chart.");
    }
}
