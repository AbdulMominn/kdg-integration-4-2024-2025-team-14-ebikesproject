document.addEventListener('DOMContentLoaded', () => {
    const uploadArea = document.getElementById('uploadArea');
    const fileInput = document.getElementById('fileInput');
    const progressContainer = document.getElementById('progressContainer');
    const progressBar = document.querySelector('.progress-bar');

    let uploadRequest = null;

// Click on area -> open file picker
    uploadArea.addEventListener('click', () => fileInput.click());

// Drag and Drop support
    uploadArea.addEventListener('dragover', e => {
        e.preventDefault();
        uploadArea.style.background = "#000000";
    });
    uploadArea.addEventListener('dragleave', e => {
        uploadArea.style.background = "white";
    });
    uploadArea.addEventListener('drop', e => {
        e.preventDefault();
        fileInput.files = e.dataTransfer.files;
        uploadFile(fileInput.files[0]);
    });

// File picked
    fileInput.addEventListener('change', () => {
        uploadFile(fileInput.files[0]);
    });


// Upload File
    function uploadFile(file) {
        progressContainer.style.display = "block";
        uploadArea.innerHTML = `<p>📄 Uploading: ${file.name}</p>`;
        const formData = new FormData();
        formData.append('fileInput', file);

        uploadRequest = new XMLHttpRequest();
        uploadRequest.open('POST', '/technician/uploadCSV'); // <-- Your server endpoint

        // Handle progress
        uploadRequest.upload.addEventListener('progress', e => {
            if (e.lengthComputable) {
                const percent = Math.round((e.loaded / e.total) * 100);
                progressBar.style.width = percent + '%';
                progressBar.setAttribute('aria-valuenow', percent);
                progressBar.textContent = percent + '%';
            }
        });

        // Handle success
        uploadRequest.onload = () => {
            if (uploadRequest.status === 200) {
                alert(uploadRequest.responseText);
            } else {
                alert(uploadRequest.responseText);
            }
            resetUpload();
        };

        // Handle error
        uploadRequest.onerror = () => {
            alert("❌ Network error during upload.");
            resetUpload();
        };

        uploadRequest.send(formData);
    }


// Reset
    function resetUpload() {
        progressContainer.style.display = "none"; // Hide progress container
        progressBar.setAttribute('aria-valuenow', 0); // Reset ARIA value
        progressBar.textContent = '0%'; // Reset progress bar text
        fileInput.value = ''; // Clear file input
        uploadArea.innerHTML = '<p>Select a CSV file to upload<br>or drag and drop it here</p>'; // Reset upload area content
        uploadArea.style.backgroundColor = 'rgba(0, 0, 0, 0.7)';
    }

});

