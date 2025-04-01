document.addEventListener('DOMContentLoaded', function () {

    const categoryTitle = document.getElementById('categoryTitle');
    const leftArrow = document.getElementById('leftArrow');
    const rightArrow = document.getElementById('rightArrow');
    const filterModal = document.getElementById('filterModal');
    const currentCategoryInput = document.getElementById('currentCategory');
    const categoryAdd = document.getElementById("add-button");

    let currentCategory = currentCategoryInput.value;

    function updateContent() {
        categoryTitle.textContent = currentCategory;
        categoryAdd.textContent = "Add " + currentCategory.slice(0, -1);

        currentCategoryInput.value = currentCategory;

        categoryAdd.setAttribute('href', (currentCategory === 'Users' ? '/superAdmin/users/add' : '/superAdmin/bikes/add'));

        // Toggle table parts
        document.getElementById('userTableHead').style.display = currentCategory === 'Users' ? 'table-header-group' : 'none';
        document.getElementById('userTableBody').style.display = currentCategory === 'Users' ? 'table-row-group' : 'none';

        document.getElementById('bikeTableHead').style.display = currentCategory === 'Bikes' ? 'table-header-group' : 'none';
        document.getElementById('bikeTableBody').style.display = currentCategory === 'Bikes' ? 'table-row-group' : 'none';
    }

    // Click event to toggle between Users and Bikes
    leftArrow.addEventListener('click', function() {
        currentCategory = currentCategory === 'Users' ? 'Bikes' : 'Users';
        updateContent();
    });

    rightArrow.addEventListener('click', function() {
        currentCategory = currentCategory === 'Users' ? 'Bikes' : 'Users';
        updateContent();
    });

    // Switch filter tab user filters/bike filters
    filterModal.addEventListener('show.bs.modal', function () {
        const filterTabs = document.getElementById('filterTabs');

        const userTabPane = document.getElementById('userFiltersTab');
        const bikeTabPane = document.getElementById('bikeFiltersTab');

        if (currentCategory === 'Users') {

            // Show only User Filters pane
            userTabPane.classList.add('show', 'active');
            bikeTabPane.classList.remove('show', 'active');

        } else {

            // Show only Bike Filters pane
            bikeTabPane.classList.add('show', 'active');
            userTabPane.classList.remove('show', 'active');
        }
    });

    updateContent();
});