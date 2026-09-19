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
    const modalChecklistVegan = document.getElementById("VEGAN");
    const modalChecklistVegetarian = document.getElementById("VEGETARIAN");
    const modalChecklistHalal = document.getElementById("HALAL");
    const modalChecklistKosher = document.getElementById("KOSHER");
    const modalChecklistDairyFree = document.getElementById("DAIRYFREE");

    try {
        //parses from json to string
        const parse = JSON.parse(listingDietary);
        const newParse = String.fromCharCode(...parse);
        console.log("listing parse:" + newParse);
        //get it into a normal format and remove []
        const parseAgain = JSON.parse(newParse).slice(1, -1);
        //remove
        const removeQuotesandWhiteSpace = parseAgain.replace(/"/g, "").replace(/ /g, "");
        console.log("remove extra parts: " + removeQuotesandWhiteSpace);

        //split into array
        const dietaryTypeList = removeQuotesandWhiteSpace.split(",");
        modalDietary.textContent=removeQuotesandWhiteSpace;

        console.log("DIETARY TYPE LIST: " + dietaryTypeList);

        //assign modal first
        modalChecklistGlutenFree.checked = false;
        modalChecklistDairyFree.checked = false;
        modalChecklistKosher.checked = false;
        modalChecklistNutFree.checked = false;
        modalChecklistHalal.checked = false;
        modalChecklistVegan.checked = false;
        modalChecklistNutFree.checked = false;

        for (let i = 0; i < dietaryTypeList.length; i++) {
            const currDietaryType = dietaryTypeList[i];
            console.log("CurrDietaryType: " + i + " " + currDietaryType );

            //i think the error is that its skipping the next if statement as it already hits gluten free???

            if (currDietaryType === "GLUTENFREE") {
                console.log("VISITS GLUTENFREE");
                modalChecklistGlutenFree.checked = true;
            }
            if (currDietaryType === "VEGAN") {
                console.log("VISITS VEGAN");
                modalChecklistVegan.checked = true;
            }
            if (currDietaryType === "VEGETARIAN") {
                console.log("VISITS VEGETARIAN");
                modalChecklistVegetarian.checked = true;
            }
            if (currDietaryType === "HALAL") {
                console.log("VISITS HALAL");
                modalChecklistHalal.checked = true;
            }
            if (currDietaryType === "KOSHER") {
                console.log("VISITS KOSHER");
                modalChecklistKosher.checked = true;
            }
            if (currDietaryType === "NUTFREE") {
                console.log("VISITS NUTFREE");
                modalChecklistNutFree.checked = true;
            }
            if (currDietaryType === "DAIRYFREE") {
                console.log("VISITS DAIRYFREE");
                modalChecklistDairyFree.checked = true;
            }
        }
    } catch (e){
        console.log("error: ",e);
    }

    //update image
    const modalImage = document.getElementById("listingImage");
    modalImage.src = listingImg;

    modalIngredients.value=listingIngredients.slice(1, -1);

    const form = cookMealModal.querySelector("form");

    //let javascript set the route

    //get the csfr tokens
    const csrfToken = document.querySelector('input[name="_csrf"]').value;
    const csrfParam = document.querySelector('input[name="_csrf"]').getAttribute('name');


    form.action = `/api/listing/${listingId}?${csrfParam}=${csrfToken}`;

});