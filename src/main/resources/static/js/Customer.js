//function to download the report in Pdf Format
function downloadPDF() {
    const element = document.body;
    const button = document.getElementById('downloadBtn');

    // Hide the button
    button.style.display = 'none';

    // Use a timeout to ensure button is hidden before capturing
    setTimeout(() => {
        const opt = {
            margin:       0.3,
            filename:     'bike-report.pdf',
            image:        { type: 'jpeg', quality: 0.98 },
            html2canvas:  { scale: 2 },
            jsPDF:        { unit: 'in', format: 'a4', orientation: 'portrait' }
        };

        html2pdf().set(opt).from(element).save().then(() => {
            // Show the button again after PDF is saved
            button.style.display = 'inline-block';
        });
    }, 100);
}