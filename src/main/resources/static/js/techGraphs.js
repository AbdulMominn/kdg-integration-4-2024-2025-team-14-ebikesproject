async function loadChart(testId) {
    const response = await fetch(`/api/testreports/${testId}/chart`);
    const data = await response.json();

    const labels = data.map(d => new Date(d.timestamp).toLocaleTimeString());
    const enginePower = data.map(d => d.enginePowerWatt);
    const wheelPower = data.map(d => d.wheelPowerWatt);
    const voltage = data.map(d => d.batteryVoltage);

    const ctx = document.getElementById("chartCanvas").getContext("2d");

    // Destroy existing chart if needed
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
                    yAxisID: 'y1',
                    borderWidth: 2
                },
                {
                    label: "Wheel Power (W)",
                    data: wheelPower,
                    yAxisID: 'y2',
                    borderWidth: 2
                },
                {
                    label: "Battery Voltage (V)",
                    data: voltage,
                    yAxisID: 'y3',
                    borderWidth: 2
                }
            ]
        },
        options: {
            responsive: true,
            interaction: {
                mode: 'index',
                intersect: false
            },
            stacked: false,
            plugins: {
                title: {
                    display: true,
                    text: "Test Report Chart"
                }
            },
            scales: {
                y1: {
                    type: 'linear',
                    position: 'left',
                    title: { display: true, text: "Engine Power" }
                },
                y2: {
                    type: 'linear',
                    position: 'right',
                    title: { display: true, text: "Wheel Power" },
                    grid: { drawOnChartArea: false }
                },
                y3: {
                    type: 'linear',
                    position: 'right',
                    title: { display: true, text: "Battery Voltage" },
                    grid: { drawOnChartArea: false }
                }
            }
        }
    });
}
