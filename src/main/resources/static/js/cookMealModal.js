//refactored from hannah's code
//function: this updates the meal modal content dynamically for the cookListings.html page.
//reference: https://getbootstrap.com/docs/5.0/components/modal/#varying-modal-content

//Due to id, this is not secure so should probably aim to transfer this to Java
const cookMealModal = document.getElementById("cookMealModal");

cookMealModal.addEventListener('show.bs.modal', function (event) {

    //get the values to from the listing
    const listingId = event.relatedTarget.getAttribute('data-bs-id');
    const listingCookId = event.relatedTarget.getAttribute('data-bs-cookId');

    console.log("listing id: " + listingId);
    console.log("listing cook id: " + listingCookId);

    const listingName = event.relatedTarget.getAttribute('data-bs-name');
    const listingPrice = event.relatedTarget.getAttribute('data-bs-price');
    const listingCuisine = event.relatedTarget.getAttribute('data-bs-cuisine');
    const listingDescription = event.relatedTarget.getAttribute('data-bs-description');
    const listingImg = event.relatedTarget.getAttribute("data-bs-image");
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
    const modalCookId = cookMealModal.querySelector('.cookId');
    const modalName = cookMealModal.querySelector('.name');
    const modalPrice = cookMealModal.querySelector('.price');
    const modalCuisine = cookMealModal.querySelector('.cuisineType');
    const modalDescription = cookMealModal.querySelector('.description');
    const modalDietary = cookMealModal.querySelector('.dietaryType');
    const modalIngredients = cookMealModal.querySelector('.ingredients');
    const modalPortions = cookMealModal.querySelector('.portions');

    const modalPickupDate = cookMealModal.querySelector('.pickupDate');
    //change to TIMES in sprint 2
    const modalPickupTime = cookMealModal.querySelector('.pickupTime');

    //address
    const modalAddress = cookMealModal.querySelector('.address');
    const modalStreetAddress = cookMealModal.querySelector('.streetAddress');
    const modalCityAddress = cookMealModal.querySelector('.cityAddress');
    const modalStateAddress = cookMealModal.querySelector('.stateAddress');
    const modalPostcodeAddress = cookMealModal.querySelector('.postcodeAddress');


    //parse pick up times
    //parses from json to string
    //CHANGE IN SPRINT 2 , this method is hard coded
    const parsePickupTime = JSON.parse(listingPickupTimes);
    const parsePickupTimeCharCode = String.fromCharCode(...parsePickupTime);
    console.log("pickup time parse:" + parsePickupTimeCharCode);
    //get it into a normal format and remove []
    const parsePickupRemoveSlice = JSON.parse(parsePickupTimeCharCode).slice(1, -1);
    const removeQuotesTime = parsePickupRemoveSlice.replace(/"/g, "");
    const removeExtraSpacePickup = removeQuotesTime.replace(/ /g, "");

    console.log("final parse: " + removeExtraSpacePickup);

    //update modal content
    modalId.value= listingId;
    modalCookId.value= listingCookId;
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
    modalPickupDate.value=listingPickupDate;
    modalPickupTime.value=removeExtraSpacePickup;

    //console.log("listing dietary:" + listingDietary);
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

        //set all false
        modalChecklistNutFree.checked=false;
        modalChecklistGlutenFree.checked=false;
        modalChecklistDairyFree.checked=false;
        modalChecklistEggFree.checked=false;
        modalChecklistSoyFree.checked=false;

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

    //if a new image has been uploaded, then dynamically uplaod the new image
    imgUpload.onchange = evt => {
        console.log("Reached img upload")
        if (imagePlacement && imgUpload.files && imgUpload.files[0]){
            console.log("Imgupload");
            imagePlacement.src = URL.createObjectURL(imgUpload.files[0]);
        }
    }

    // working but comment out to experiment
    modalIngredients.value=listingIngredients.slice(1, -1);

    //tag display area
    const display = document.getElementById("display");

    //to remove tags when we click off
    display.innerHTML = "";

    /* Dynamically populate tags */

    //clean up list

    const sliceIngredientBracket = listingIngredients.slice(1, -1);

    //TEMP but this is the valid array  -> trim white space using map
    let ingredientsList = sliceIngredientBracket.split(",").map(item => item.trim());

    for (let i = 0; i < ingredientsList.length; i++){
        console.log("curr ingredient: " + ingredientsList);
        const createTag = document.createElement("span");
        //remove trailiing white space at the start
        const ingredient = ingredientsList[i].trimStart();

        createTag.textContent=ingredient;
        createTag.className="tag";
        display.appendChild(createTag);
    }


    //Dynamically create tags (UI) and retrieve from the database
    const addIngredientsBtn = document.getElementById("addIngredientsBtn");
    const ingredientsInput = document.getElementById("ingredientsInput");
    let ingredients = document.getElementById("ingredients");

    console.log("script running");

    //wait for button click
    addIngredientsBtn.addEventListener('click', () => {
            const createTag = document.createElement("span");
            const ingredient = ingredientsInput.value.trim();
            //console.log("listing: " + ingredient);

            ingredientsList.push(ingredient);

            if (ingredient !== ""){
                createTag.textContent=ingredient;
                createTag.className="tag";
            }
            else {
                return;
            }
            display.appendChild(createTag);
            ingredients.value = ingredientsList.join(', ');
            modalIngredients.value = ingredientsList.join(', ');
            //reset input
            ingredientsInput.value ="";
        }
    )

    //delete items by clicking on them
    //retrieve the elements within the div
    const displayTagElements = display.querySelectorAll('*');

    //look into the display div for each item, remove if clicked on
    displayTagElements.forEach((item) => {
        item.addEventListener('click', (e) => {
            const currTag = e.target.textContent.trim();
            const index = ingredientsList.includes(currTag);
            console.log("index of ignredient: " + index);

            ingredientsList = ingredientsList.filter(ingredient => ingredient !== currTag);
            ingredients.value = ingredientsList.join(', ');
            modalIngredients.value = ingredientsList.join(', ');
            console.log("updatedIngredients: " + ingredientsList);
            console.log("val removed: " + currTag);
            ingredients = ingredientsList;
            e.target.remove();
        })
    });


    // POSTING AND FORM
    const form = cookMealModal.querySelector("form");

    //let javascript set the route

    //get the csfr tokens
    const csrfToken = document.querySelector('input[name="_csrf"]').value;
    const csrfParam = document.querySelector('input[name="_csrf"]').getAttribute('name');


    form.action = `/api/listing/${listingId}?${csrfParam}=${csrfToken}`;

});

