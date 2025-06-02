let selectedBikeDetails = {};

// Store selected bike details globally
async function loadBikeDetails() {
    const bikeId = document.getElementById("BikeOptions").value;
    if (!bikeId) {
        console.warn("No bike selected");
        return;
    }

    // Show loading message while fetching data
    document.getElementById("statusMessage").textContent = "Loading bike details...";
    try {
        const response = await fetch(`/api/bikes/${bikeId}`);
        if (!response.ok) {
            throw new Error("Network response was not ok: " + response.status);
        }
        selectedBikeDetails = await response.json();
        console.log("Bike details stored:", selectedBikeDetails);
        document.getElementById("statusMessage").textContent = ""; // Clear message
    } catch (error) {
        console.error("Error loading bike details:", error);
        document.getElementById("statusMessage").textContent = `Error: ${error.message}`;
    }
}

document.addEventListener('DOMContentLoaded', function () {
    const checkboxes = document.querySelectorAll('.form-check-input');
    const activateBtn = document.getElementById("activateTestBtn");
    const modalElement = document.getElementById('activationModal');
    const modal = bootstrap.Modal.getOrCreateInstance(modalElement);

    function validateChecklist() {
        const allChecked = Array.from(checkboxes).every(cb => cb.checked);
        activateBtn.style.display = allChecked ? 'inline-block' : 'none';
    }

    checkboxes.forEach(cb => cb.addEventListener('change', validateChecklist));
    activateBtn.addEventListener('click', () => modal.show());

    document.getElementById("BikeOptions").addEventListener("change", loadBikeDetails);
    document.getElementById("startTestForm").addEventListener('submit', startTest);
});

// Start test
async function startTest(event) {
    event.preventDefault();

    const startButton = event.target.querySelector('button[type="submit"]');
    startButton.disabled = true;
    startButton.innerHTML = 'Starting Test <span class="spinner-border spinner-border-sm"></span>';

    const customerId = document.getElementById("CustomerOptions").value;
    const bikeId = document.getElementById("BikeOptions").value;
    const testBenchId = document.getElementById("TestBench").value;

    const formData = {
        type: document.getElementById("TestType").value,
        maxSupport: selectedBikeDetails.maxSupport,
        batteryCapacity: selectedBikeDetails.batteryCapacity,
        enginePowerMax: selectedBikeDetails.enginePowerMax,
        enginePowerNominal: selectedBikeDetails.enginePowerNominal,
        engineTorque: selectedBikeDetails.engineTorque
    };

    try {
        const response = await fetch(`/api/test?userVehicleId=${bikeId}&testBenchId=${testBenchId}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Accept': 'application/json'
            },
            body: JSON.stringify(formData)
        });

        if (!response.ok) {
            throw new Error('Failed to start test');
        }

        const testResponse = await response.json();
        const testId = testResponse.id;

        document.getElementById("statusMessage").textContent = 'Test started. Monitoring progress...';
        document.getElementById("progressBar").style.display = 'block';

        await startPolling(testId);

        // Optional: Reset form after starting
        document.getElementById("startTestForm").reset();
    } catch (error) {
        document.getElementById("statusMessage").textContent = `Error: ${error.message}`;
    } finally {
        startButton.disabled = false;
        startButton.innerHTML = 'Start Test';
    }
}

// Polling test status
async function startPolling(testId) {
    const startTime = Date.now();
    const progressBar = document.getElementById("progressBar");
    const progressBarInner = document.getElementById("progressBarInner");
    const statusMessage = document.getElementById("statusMessage");

    progressBar.style.display = "block";

    const timerInterval = setInterval(async () => {
        try {
            const response = await fetch(`/api/test/${testId}`);
            if (!response.ok) throw new Error('Failed to fetch test status');

            const status = await response.json();
            console.log("Test status response:", status);

            if (!status.state) throw new Error('Test status is missing state');

            const elapsed = Math.floor((Date.now() - startTime) / 1000);
            let progress = 0;

            if (status.state === 'STARTED' || status.state === 'IN_PROGRESS') {
                progress = Math.min(elapsed, 100);
            } else if (status.state === 'COMPLETED') {
                progress = 100;
            }

            // Update progress bar UI
            progressBarInner.style.width = `${progress}%`;
            progressBarInner.setAttribute("aria-valuenow", progress);
            progressBarInner.textContent = `${progress}%`;


            statusMessage.textContent = `Test running for ${elapsed} seconds - Status: ${status.state}`;

            if (status.state === 'COMPLETED') {
                clearInterval(timerInterval);
                statusMessage.textContent = "Test completed! Downloading report...";
                await downloadReport(testId);
            }
        } catch (error) {
            clearInterval(timerInterval);
            statusMessage.textContent = `Error: ${error.message}`;
        }
    }, 3000); // Poll every 3 seconds
}

// Download report
async function downloadReport(testId) {
    try {
        const response = await fetch(`/api/test/${testId}/report`);
        if (!response.ok) throw new Error('Failed to download report');

        const blob = await response.blob();
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = `test-report-${testId}.csv`;
        document.body.appendChild(a);
        a.click();
        window.URL.revokeObjectURL(url);
    } catch (error) {
        document.getElementById("statusMessage").textContent = `Error: ${error.message}`;
    }
}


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
                    $bikeSelect.append(`<option value="${bike.id}">${bike.chassisNumber}</option>`);
                });
            },
            error: function () {
                alert("Failed to load bikes");
            }
        });
    });
});



