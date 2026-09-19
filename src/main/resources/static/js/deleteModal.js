//refactored from hannah's code
//function: this updates the meal modal content dynamically for the cookListings.html page.
//reference: https://getbootstrap.com/docs/5.0/components/modal/#varying-modal-content

//Due to id, this is not secure so should probably aim to transfer this to Java
const deleteModal = document.getElementById("deleteModal");

deleteModal.addEventListener('show.bs.modal', function (event) {

    const id = event.relatedTarget.getAttribute('data-bs-id');
    console.log("listing id " + id);
    // POSTING AND FORM
    const form = deleteModal.querySelector("form");

    //get the csfr tokens
    //const csrfToken = document.querySelector('input[name="_csrf"]').value;
    //const csrfParam = document.querySelector('input[name="_csrf"]').getAttribute('name');


    form.action = `/api/listing/delete/${id}`;
});

