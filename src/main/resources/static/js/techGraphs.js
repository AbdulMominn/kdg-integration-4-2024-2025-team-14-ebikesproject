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

        const enginePower = data.map(d => d.enginePowerWatt);
        const wheelPower = data.map(d => d.wheelPowerWatt);
        const voltage = data.map(d => d.batteryVoltage);
        const speed = data.map(d => d.bikeWheelSpeedKmh);

        const ctx = document.getElementById("chartCanvas").getContext("2d");

        if (window.testChartInstance) {
            window.testChartInstance.destroy();
        }

        window.testChartInstance = new Chart(ctx, {
            type: 'line',
            data: {
                labels,
                datasets: [
                    {
                        label: "Engine Power (W)",
                        data: enginePower,
                        borderWidth: 2,
                        yAxisID: 'y1'
                    },
                    {
                        label: "Wheel Power (W)",
                        data: wheelPower,
                        borderWidth: 2,
                        yAxisID: 'y2'
                    },
                    {
                        label: "Battery Voltage (V)",
                        data: voltage,
                        borderWidth: 2,
                        yAxisID: 'y3'
                    },
                    {
                        label: "Speed (km/h)",
                        data: speed,
                        borderWidth: 2,
                        yAxisID: 'y4'
                    }
                ]
            },
            options: {
                responsive: true,
                interaction: { mode: 'index', intersect: false },
                stacked: false,
                plugins: {
                    title: {
                        display: true,
                        text: 'Live Test Report Graph'
                    }
                },
                scales: {
                    y1: {
                        type: 'linear',
                        position: 'left',
                        title: { display: true, text: 'Engine Power' }
                    },
                    y2: {
                        type: 'linear',
                        position: 'right',
                        title: { display: true, text: 'Wheel Power' },
                        grid: { drawOnChartArea: false }
                    },
                    y3: {
                        type: 'linear',
                        position: 'left',
                        title: { display: true, text: 'Battery Voltage' },
                        grid: { drawOnChartArea: false }
                    },
                    y4: {
                        type: 'linear',
                        position: 'right',
                        title: { display: true, text: 'Speed (km/h)' },
                        grid: { drawOnChartArea: false }
                    }
                }
            }
        });
    } catch (error) {
        console.error("Chart error:", error);
        alert("Failed to load chart.");
    }
}
