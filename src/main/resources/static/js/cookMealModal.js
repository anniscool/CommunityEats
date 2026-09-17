//refactored from hannah's code
//function: this updates the meal modal content dynamically for the cookListings.html page.
//reference: https://getbootstrap.com/docs/5.0/components/modal/#varying-modal-content
const cookMealModal = document.getElementById("cookMealModal");

cookMealModal.addEventListener('show.bs.modal', function (event) {

    //get the values to from the listing
    const listingId = event.relatedTarget.getAttribute('data-bs-id');
    console.log("listing id: " + listingId);
    const listingName = event.relatedTarget.getAttribute('data-bs-name');
    const listingPrice = event.relatedTarget.getAttribute('data-bs-price');
    const listingCuisine = event.relatedTarget.getAttribute('data-bs-cuisine');
    const listingDescription = event.relatedTarget.getAttribute('data-bs-description');
    const listingImg = event.relatedTarget.getAttribute("data-bs-image");

    console.log("LISTING IMG:" + listingImg);

    //get listingDietary as an array. first remove json brackets at start and end. then split
    let listingDietary = event.relatedTarget.getAttribute('data-bs-dietary').slice(1, -1);
    listingDietary = listingDietary.split(',');

    const listingIngredients = event.relatedTarget.getAttribute('data-bs-ingredients');
    const listingAddress = event.relatedTarget.getAttribute('data-bs-address');
    const listingPortions = event.relatedTarget.getAttribute('data-bs-portions');
    const listingPickupDate = event.relatedTarget.getAttribute("data-bs-pickupDate");
    const listingPickupTimes = event.relatedTarget.getAttribute("data-bs-pickupTimes");

    //get modal content
    const modalId = cookMealModal.querySelector('.id');
    const modalName = cookMealModal.querySelector('.name');
    const modalPrice = cookMealModal.querySelector('.price');
    const modalCuisine = cookMealModal.querySelector('.cuisineType');
    const modalDescription = cookMealModal.querySelector('.description');
    const modalDietary = cookMealModal.querySelector('.dietaryType');
    const modalIngredients = cookMealModal.querySelector('.ingredients');
    const modalAddress = cookMealModal.querySelector('.address');
    const modalPortions = cookMealModal.querySelector('.portions');
    //const modalPickupDate = cookMealModal.querySelector('.pickupDate');
    //const modalPickupTimes = cookMealModal.querySelector('.pickupTimes');

    //update modal content
    modalId.value= listingId;
    modalName.value=listingName;
    modalPrice.value=listingPrice;
    modalDescription.value=listingDescription;
    modalAddress.value=listingAddress;
    modalPortions.value=listingPortions;
    modalCuisine.value=listingCuisine;

    //update image
    const modalImage = document.getElementById("listingImage");
    modalImage.src = listingImg;

    modalIngredients.value=listingIngredients.slice(1, -1);
    //modalDietary.textContent=listingDietary;

    const form = cookMealModal.querySelector("form");

    //let javascript set the route
    form.action = `/api/listing/${listingId}`;

//    modalIngredients.value=listingIngredients.slice(1, -1);

    //stops the script -> debug
    //modalDietary.textContent=listingDietary;
    //Console.log("ingredients " + listingIngredients);

    //modalPickupDate.textContent=listingPickupDate;
    //modalPickupTimes.textContent=listingPickupTimes.slice(1, -1);

    //update dietary type

    //remove previous children if another modal was opened

    modalDietary.replaceChildren();
    console.log("modal dietary: " + modalDietary);
    /*
    for (let i = 0 ; i < listingDietary.length; i++) {
        let dietaryTag = document.createElement("p");

        //style the tag and add the text content
        dietaryTag.className = 'tag d-inline-block me-1';
        dietaryTag.textContent = listingDietary[i];
        console.log("dietary type is " + listingDietary[i]);
        console.log("parse attempt" + JSON.parse(listingDietary[i]));
        //add it to dom
        modalDietary.appendChild(dietaryTag);
    }
*/


});