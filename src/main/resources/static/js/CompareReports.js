document.addEventListener("DOMContentLoaded", () => {
    const clearbtn = document.getElementById("ClearCompareButton");
    if (clearbtn) {
        clearbtn.addEventListener("click", function () {
            $('#test-reports').hide();
            $('.allTests').show();
        });
    } else {
        console.error("ClearCompareButton not found");
    }
});

// First test dropdown click
$(document).on('click', '#firstTestDropdown .dropdown-item', function (e) {
    e.preventDefault();
    let testId = $(this).text().trim();
    $('#firstTestDropdownBtn').text(`Test ${testId}`);
    loadTestReport(testId, 1);
});

// Second test dropdown click
$(document).on('click', '#secondTestDropdown .dropdown-item', function (e) {
    e.preventDefault();
    let testId = $(this).text().trim();
    $('#secondTestDropdownBtn').text(`Test ${testId}`);
    loadTestReport(testId, 2);
});


function loadTestReport(testId,slot){
    $.ajax({
        url: `/customer/tests?testId=${testId}`,
        method: 'GET',
        success: function (test) {
            console.log("Test Recieved:" , test)
            const containerId = slot === 1 ? '#test1-report' : '#test2-report';
            $('.allTests').hide();
            $('#test-reports').show();
            $(containerId).html(createTestCard(test));
        },
        error: function (){
            alert('Error loading test data')
        }

    });

}

function createTestCard(test) {
    return `
      <div class="test-card p-3">
        <h5>Test #${test.testId}</h5>
        <small class="text-muted">${test.startTimestamp ? test.startTimestamp.split("T")[0] : 'N/A'}</small>
        <hr>
        <div class="test-metric"><strong>Motor Power (max):</strong><br>${test.maxEnginePower != null ? test.maxEnginePower + ' W' : 'N/A'}</div>
        <div class="test-metric"><strong>Motor Power Deviation:</strong><br>${test.enginePowerDeviation != null ? test.enginePowerDeviation + '%' : 'N/A'}</div>
        <div class="test-metric"><strong>Motor Torque (max):</strong><br>${test.maxEngineTorque != null ? test.maxEngineTorque + ' Nm' : 'N/A'}</div>
        <div class="test-metric"><strong>Torque Deviation:</strong><br>${test.engineTorqueDeviation != null ? test.engineTorqueDeviation + '%' : 'N/A'}</div>
        <div class="test-metric"><strong>Wheel Power (max):</strong><br>${test.maxWheelPower != null ? test.maxWheelPower + ' W' : 'N/A'}</div>
        <div class="test-metric"><strong>Wheel Power Deviation:</strong><br>${test.maxWheelPowerDeviation != null ? test.maxWheelPowerDeviation + '%' : 'N/A'}</div>

        <div class="test-metric"><strong>Procedure Score:</strong><br>${renderScore(test.testProcedureOverviewScore)}</div>

        <div class="test-metric"><strong>Battery Capacity:</strong><br>${test.availableCapacity != null ? test.availableCapacity + ' Wh' : 'N/A'}</div>
        <div class="test-metric"><strong>Battery Health:</strong><br>${test.batteryHealth != null ? test.batteryHealth + ' %' : 'N/A'}</div>
        <div class="test-metric"><strong>Battery Score:</strong><br>${renderScore(test.batteryHealthScore)}</div>

        <div class="test-metric"><strong>Avg. Motor Power:</strong><br>${test.averageEnginePower != null ? test.averageEnginePower + ' W' : 'N/A'}</div>
        <div class="test-metric"><strong>Temperature Rise:</strong><br>${test.temperatureRange != null ? test.temperatureRange + ' °C/Wh' : 'N/A'}</div>
      </div>
    `;


}

function renderScore(score) {
    if (score == null) return 'N/A';
    const colorClass = score >= 80 ? 'score-green' : score >= 40 ? 'score-orange' : 'score-red';
    return `<span class="${colorClass}">${score}</span>`;
}

