//note: if we need more javascript then lets create different files

//functions used for search.html - this hides/shows the filter popup
function hideFilter() {
    let filter = document.getElementById("filter");
    filter.classList.toggle("hidden");
}

//function: this updates the meal modal content dynamically for the search.html page.
//reference: https://getbootstrap.com/docs/5.0/components/modal/#varying-modal-content
const mealModal = document.getElementById("mealModal");

mealModal.addEventListener('show.bs.modal', function (event) {
    //get the values to from the listing
    const listingName = event.relatedTarget.getAttribute('data-bs-name');
    const listingPrice = event.relatedTarget.getAttribute('data-bs-price');
    const listingCuisine = event.relatedTarget.getAttribute('data-bs-cuisine');
    const listingDescription = event.relatedTarget.getAttribute('data-bs-description');
    const listingDietary = event.relatedTarget.getAttribute('data-bs-dietary');
    const listingIngredients = event.relatedTarget.getAttribute('data-bs-ingredients');
    const listingAddress = event.relatedTarget.getAttribute('data-bs-address');
    const listingPortions = event.relatedTarget.getAttribute('data-bs-portions');
    const listingPickupDate = event.relatedTarget.getAttribute("data-bs-pickupDate");
    const listingImg = event.relatedTarget.getAttribute("data-bs-image");
    //pickup time

    //console.log(listingIngredients);

    //get modal content
    const modalName = mealModal.querySelector('.name');
    const modalPrice = mealModal.querySelector('.price');
    const modalCuisine = mealModal.querySelector('.cuisine');
    const modalDescription = mealModal.querySelector('.description');
    const modalDietary = mealModal.querySelector('.dietary');
    const modalIngredients = mealModal.querySelector('.ingredients');
    const modalAddress = mealModal.querySelector('.address');
    const modalPortions = mealModal.querySelector('.portions');
    const modalPickupDate = mealModal.querySelector('.pickupDate');

    //update modal content
    modalName.textContent=listingName;
    modalPrice.textContent="Cost per serve: $" + listingPrice;
    modalCuisine.textContent=listingCuisine;
    modalDescription.textContent=listingDescription;
    modalDietary.textContent=listingDietary;
    //Console.log("ingredients " + listingIngredients);
    modalIngredients.textContent=listingIngredients.slice(1, -1);
    modalAddress.textContent=listingAddress;
    modalPortions.textContent=listingPortions;
    modalPickupDate.textContent=listingPickupDate;

    // console.log("listing image link is " + listingImg);
    //update image
    const modalImage = document.getElementById("listingImage");
    modalImage.src = listingImg;
    //console.log("lisiting image is " + listingImg);
});