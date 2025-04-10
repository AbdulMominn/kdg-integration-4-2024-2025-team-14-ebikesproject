// document.addEventListener('DOMContentLoaded', function () {
//     const checkboxes = document.querySelectorAll('.form-check-input');
//     const activateBtn = document.getElementById('activateTestBtn');
//     const modalElement = document.getElementById('activationModal');
//
//     // ✅ Use the Bootstrap Modal class safely
//     const modal = bootstrap.Modal.getOrCreateInstance(modalElement);
//
//     function validateChecklist() {
//         const allChecked = Array.from(checkboxes).every(cb => cb.checked);
//         activateBtn.style.display = allChecked ? 'inline-block' : 'none';
//     }
//
//     checkboxes.forEach(cb => cb.addEventListener('change', validateChecklist));
//
//     activateBtn.addEventListener('click', () => {
//         modal.show();
//     });
// });
// //
let selectedBikeDetails = {};

// Store selected bike details globally
async function loadBikeDetails() {
    let bikeId = document.getElementById("BikeOptions").value;
    if (!bikeId) {
        console.warn("No bike selected");
        return;
    }
    try {
        const response = await fetch(`/api/bikes/${bikeId}`);
        if (!response.ok) {
            throw new Error("Network response was not ok: " + response.status);
        }
        selectedBikeDetails = await response.json(); // Store details globally
        console.log("Bike details stored:", selectedBikeDetails);
    } catch (error) {
        console.error("Error loading bike details:", error);
    }
}

document.addEventListener('DOMContentLoaded', function () {
    const checkboxes = document.querySelectorAll('.form-check-input');
    const activateBtn = document.getElementById('activateTestBtn');
    const modalElement = document.getElementById('activationModal');

    // Use the Bootstrap Modal class safely
    const modal = bootstrap.Modal.getOrCreateInstance(modalElement);

    // Validate checklist
    function validateChecklist() {
        const allChecked = Array.from(checkboxes).every(cb => cb.checked);
        activateBtn.style.display = allChecked ? 'inline-block' : 'none';
    }

    // Listen for checkbox changes
    checkboxes.forEach(cb => cb.addEventListener('change', validateChecklist));

    // Open modal when "Start Test" button is clicked
    activateBtn.addEventListener('click', () => {
        modal.show();
    });

    // Load bike details when bike is selected
    document.getElementById("BikeOptions").addEventListener("change", loadBikeDetails);

    // Start test on form submit
    document.getElementById("startTestForm").addEventListener('submit', startTest);
});

// Start test function
async function startTest(event) {
    event.preventDefault();

    const startButton = event.target.querySelector('button[type="submit"]');
    startButton.disabled = true;
    startButton.innerHTML = 'Starting Test <span class="spinner-border spinner-border-sm"></span>';

    const customerId = document.getElementById("CustomerOptions").value;
    const bikeId = document.getElementById("BikeOptions").value;

    const formData = {
        type: document.getElementById("TestType").value,
        maxSupport: selectedBikeDetails.maxSupport,
        batteryCapacity: selectedBikeDetails.batteryCapacity,
        enginePowerMax: selectedBikeDetails.enginePowerMax,
        enginePowerNominal: selectedBikeDetails.enginePowerNominal,
        engineTorque: selectedBikeDetails.engineTorque
    };

    try {
        const response = await fetch(`/api/test?bikeId=${bikeId}&customerId=${customerId}`, {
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
    } catch (error) {
        document.getElementById("statusMessage").textContent = `Error: ${error.message}`;
    } finally {
        startButton.disabled = false;
        startButton.innerHTML = 'Start Test';
    }
}

// Polling function to monitor test progress
async function startPolling(testId) {
    const startTime = Date.now();

    const timerInterval = setInterval(async () => {
        try {
            const response = await fetch(`/api/test/${testId}`);

            if (!response.ok) {
                throw new Error('Failed to fetch test status');
            }

            const status = await response.json();

            // Ensure the response has a 'state' property
            if (!status.state) {
                throw new Error('Test status is missing state');
            }

            // Get the elapsed time since the test started
            const elapsed = Math.floor((Date.now() - startTime) / 1000);

            let progress = 0;

            // Calculate progress if the test is still in progress
            if (status.state === 'IN_PROGRESS') {
                // Use elapsed time to show progress, adjust this logic if the test takes longer or shorter
                progress = Math.min(elapsed / 100, 100);  // Assuming test duration is around 100 seconds
            } else if (status.state === 'COMPLETED') {
                progress = 100;  // Set progress to 100 when completed
            }

            // Show the progress bar if it was hidden before
            if (document.getElementById("progressBar").style.display === "none") {
                document.getElementById("progressBar").style.display = "block";
            }

            // Update the progress bar with the new value
            document.getElementById("progressBarInner").style.width = `${progress}%`;
            document.getElementById("statusMessage").textContent = `Test running for ${elapsed} seconds - Status: ${status.state}`;

            // If the test is completed, stop polling and download the report
            if (status.state === 'COMPLETED') {
                clearInterval(timerInterval);
                await downloadReport(testId);
            }
        } catch (error) {
            // Stop the polling interval and show the error message
            clearInterval(timerInterval);
            document.getElementById("statusMessage").textContent = `Error: ${error.message}`;
        }
    }, 3000);  // Poll every 3 seconds
}

// Download report after test completion
async function downloadReport(testId) {
    try {
        const response = await fetch(`/api/test/${testId}/report`);
        if (!response.ok) {
            throw new Error('Failed to download report');
        }

        const blob = await response.blob();
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = 'report.csv';
        document.body.appendChild(a);
        a.click();
        window.URL.revokeObjectURL(url);
    } catch (error) {
        document.getElementById("statusMessage").textContent = `Error: ${error.message}`;
    }
}
