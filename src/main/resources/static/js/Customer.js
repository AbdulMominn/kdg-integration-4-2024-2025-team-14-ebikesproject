function downloadPDF() {
    const element = document.body;
    const button = document.getElementById('downloadBtn');

    // Hide the button
    button.style.display = 'none';

    setTimeout(() => {
        const opt = {
            margin:       [0.5, 0.5], // Top/bottom, left/right in inches
            filename:     'bike-report.pdf',
            image:        { type: 'jpeg', quality: 0.98 },
            html2canvas:  {
                scale: 2,
                useCORS: true, // Enable if you're using external images
                allowTaint: true,
                scrollY: 0
            },
            jsPDF:        { unit: 'in', format: 'a4', orientation: 'portrait' },
            pagebreak:    { mode: ['avoid-all', 'css', 'legacy'] } // Ensures multi-page layout
        };

        html2pdf().set(opt).from(element).save().then(() => {
            // Show the button again
            button.style.display = 'inline-block';
        });
    }, 200); // Delay ensures button is hidden before render
}
