//refactored from hannah's code
//function: this updates the meal modal content dynamically for the cookListings.html page.
//reference: https://getbootstrap.com/docs/5.0/components/modal/#varying-modal-content

//Due to id, this is not secure so should probably aim to transfer this to Java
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

    let listingDietary = event.relatedTarget.getAttribute('data-bs-dietary');

    const listingIngredients = event.relatedTarget.getAttribute('data-bs-ingredients');

    const listingStreetAddress = event.relatedTarget.getAttribute('data-bs-streetAddress');
    const listingCityAddress = event.relatedTarget.getAttribute('data-bs-cityAddress');
    const listingPostcodeAddress = event.relatedTarget.getAttribute('data-bs-postcodeAddress');
    const listingStateAddress = event.relatedTarget.getAttribute('data-bs-stateAddress');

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
    const modalPortions = cookMealModal.querySelector('.portions');
    //const modalPickupDate = cookMealModal.querySelector('.pickupDate');
    //const modalPickupTimes = cookMealModal.querySelector('.pickupTimes');

    //address
    const modalAddress = cookMealModal.querySelector('.address');
    const modalStreetAddress = cookMealModal.querySelector('.streetAddress');
    const modalCityAddress = cookMealModal.querySelector('.cityAddress');
    const modalStateAddress = cookMealModal.querySelector('.stateAddress');
    const modalPostcodeAddress = cookMealModal.querySelector('.postcodeAddress');

    //update modal content
    modalId.value= listingId;
    modalName.value=listingName;
    modalPrice.value=listingPrice;
    modalDescription.value=listingDescription;
    modalStreetAddress.value=listingStreetAddress;
    modalCityAddress.value=listingCityAddress;
    modalStateAddress.value=listingStateAddress;
    modalPostcodeAddress.value=listingPostcodeAddress;
    modalAddress.value=listingStreetAddress + ", " + listingCityAddress + ", " + listingStateAddress + " " + listingPostcodeAddress;
    modalPortions.value=listingPortions;
    modalCuisine.value=listingCuisine;

    console.log("listing dietary:" + listingDietary);
    const modalChecklistGlutenFree = document.getElementById("GLUTENFREE");
    const modalChecklistNutFree = document.getElementById("NUTFREE");
    const modalChecklistSoyFree = document.getElementById("SOYFREE");
    const modalChecklistEggFree = document.getElementById("EGGFREE");
    const modalChecklistDairyFree = document.getElementById("DAIRYFREE");
    const modalChecklistLactoseFree = document.getElementById("LACTOSEFREE");

    try {
        //parses from json to string
        const parse = JSON.parse(listingDietary);
        const newParse = String.fromCharCode(...parse);
        console.log("listing parse:" + newParse);
        //get it into a normal format and remove []
        const parseAgain = JSON.parse(newParse).slice(1, -1);
        const removeQuotes = parseAgain.replace(/"/g, "");
        const removeExtraSpaces = removeQuotes.replace(/ /g, "");
        console.log("remove: " + removeExtraSpaces);

        //split into array
        const dietaryTypeList = removeExtraSpaces.split(",");

        modalDietary.textContent=removeExtraSpaces;

        for (let i = 0; i < dietaryTypeList.length; i++) {
            const currDietaryType = dietaryTypeList[i];
            console.log("CurrDietaryType: " + i + " " + currDietaryType );
            if (currDietaryType === "GLUTENFREE") {
                modalChecklistGlutenFree.checked = true;
            }
            if (currDietaryType === "LACTOSEFREE") {
                modalChecklistLactoseFree.checked = true;
            }
            if (currDietaryType === "SOYFREE") {
                modalChecklistSoyFree.checked = true;
            }
            if (currDietaryType === "EGGFREE") {
                modalChecklistEggFree.checked = true;
            }
            if (currDietaryType === "DAIRYFREE") {
                modalChecklistDairyFree.checked = true;
            }
            if (currDietaryType === "NUTFREE"){
                modalChecklistNutFree.checked = true;
            }
        }

    } catch (e){
        console.log("error: ",e);
    }

    //IMAGE UPDATING

    //update image in api
    const modalImage = document.getElementById("listingImage");

    //preload
    modalImage.src = listingImg;

    //upload image in the view
    const imgUpload = document.getElementById("imageFile");
    const imagePlacement = document.getElementById("listingImage");

    //if a new image has been uploaded
    //https://stackoverflow.com/questions/4459379/preview-an-image-before-it-is-uploaded
    imgUpload.onchange = evt => {
        console.log("Reached img upload")
        if (imagePlacement && imgUpload.files && imgUpload.files[0]){
            console.log("Imgupload");
            imagePlacement.src = URL.createObjectURL(imgUpload.files[0]);
        }
    }

    modalIngredients.value=listingIngredients.slice(1, -1);

    // POSTING AND FORM

    const form = cookMealModal.querySelector("form");

    //let javascript set the route

    //get the csfr tokens
    const csrfToken = document.querySelector('input[name="_csrf"]').value;
    const csrfParam = document.querySelector('input[name="_csrf"]').getAttribute('name');


    form.action = `/api/listing/${listingId}?${csrfParam}=${csrfToken}`;

});

