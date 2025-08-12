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

    // Attribute checkbox change → update chart
    $('#attributeCheckboxes input[type="checkbox"]').on('change', function () {
        const testId = $('#TestOptions').val();
        if (testId) {
            loadChart(testId);
        }
    });

    // Normalized checkbox change → update chart
    $('input[value="normalized"]').on('change', function () {
        const testId = $('#TestOptions').val();
        if (testId) {
            loadChart(testId);
        }
    });
});

async function loadChart(testId) {
    try {
        const response = await fetch(`/api/testreports/${testId}/chart`);
        let data = await response.json();

        if (!data.length) {
            alert("No data available for this test.");
            return;
        }

        // Get the selected attributes
        const selectedAttributes = [];
        document.querySelectorAll('#attributeCheckboxes input[type="checkbox"]:checked')
            .forEach(cb => selectedAttributes.push(cb.value));
        const normalize = document.querySelector('input[value="normalized"]').checked;

        // 1. Reduce to one record every 5 seconds
        const filteredData = [];
        let lastTimestamp = null;
        data.forEach(record => {
            const ts = new Date(record.timestamp).getTime();
            // Keep the first record, then only those at least 5s apart
            if (lastTimestamp === null || ts - lastTimestamp >= 5000) {
                filteredData.push(record);
                lastTimestamp = ts;
            }
        });
        data = filteredData;

        // 2. Build labels and datasets as in your original code…
        const labels = data.map(d => new Date(d.timestamp).toLocaleTimeString());
        const datasets = [];
        const yAxes = {};

        selectedAttributes.forEach((attr, index) => {
            let values = data.map(d => d[attr]);
            if (normalize) {
                const min = Math.min(...values);
                const max = Math.max(...values);
                values = values.map(val => (max - min === 0) ? 0 : (val - min) / (max - min));
            }

            const yAxisId = normalize ? 'y' : `y${index + 1}`;
            const axisPosition = index % 2 === 0 ? 'left' : 'right';

            datasets.push({
                label: normalize ? `${attr} (normalized)` : attr,
                data: values,
                yAxisID: yAxisId,
                borderWidth: 2,
                tension: 0.3
            });

            if (!yAxes[yAxisId]) {
                yAxes[yAxisId] = {
                    type: 'linear',
                    position: normalize ? 'left' : axisPosition,
                    title: { display: true, text: normalize ? 'Normalized Value (0–1)' : attr },
                    min: normalize ? 0 : undefined,
                    max: normalize ? 1 : undefined,
                    grid: { drawOnChartArea: normalize }
                };
            }
        });

        // 3. Create the chart (unchanged)
        const ctx = document.getElementById("chartCanvas").getContext("2d");
        if (window.testChartInstance) {
            window.testChartInstance.destroy();
        }
        window.testChartInstance = new Chart(ctx, {
            type: 'line',
            data: { labels, datasets },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                interaction: { mode: 'index', intersect: false },
                stacked: false,
                plugins: {
                    title: {
                        display: true,
                        text: normalize
                            ? 'Live Test Report Graph (Normalized)'
                            : 'Live Test Report Graph'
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
