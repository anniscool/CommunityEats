//refactored from hannah's code
//function: this updates the meal modal content dynamically for the cookListings.html page.
//reference: https://getbootstrap.com/docs/5.0/components/modal/#varying-modal-content
//Due to id, this is not secure so should probably aim to transfer this to Java
const cookMealModal = document.getElementById("cookMealModal");

cookMealModal.addEventListener('show.bs.modal', function (event) {
    //get the values to from the listing
    const listingId = event.relatedTarget.getAttribute('data-bs-id');
    const listingCookId = event.relatedTarget.getAttribute('data-bs-cookId');
    const listingName = event.relatedTarget.getAttribute('data-bs-name');
    const listingPrice = event.relatedTarget.getAttribute('data-bs-price');
    const listingCuisine = event.relatedTarget.getAttribute('data-bs-cuisine');
    const listingDescription = event.relatedTarget.getAttribute('data-bs-description');
    const listingImg = event.relatedTarget.getAttribute("data-bs-image");
    let listingDietary = event.relatedTarget.getAttribute('data-bs-dietary');
    let listingDietaryPreference = event.relatedTarget.getAttribute('data-bs-dietaryPreference');
    const listingIngredients = event.relatedTarget.getAttribute('data-bs-ingredients');

    const listingStreetAddress = event.relatedTarget.getAttribute('data-bs-streetAddress');
    console.log(listingStreetAddress);
    const listingCityAddress = event.relatedTarget.getAttribute('data-bs-cityAddress');
    const listingPostcodeAddress = event.relatedTarget.getAttribute('data-bs-postcodeAddress');
    const listingStateAddress = event.relatedTarget.getAttribute('data-bs-stateAddress');

    const listingPortions = event.relatedTarget.getAttribute('data-bs-portions');

    const listingPickupDate = event.relatedTarget.getAttribute("data-bs-pickupDate");
    console.log(listingPickupDate);
    const listingPickupTimes = event.relatedTarget.getAttribute("data-bs-pickupTimes");
    console.log(listingPickupTimes);
    console.log("the type of the pickup times is: " + typeof listingPickupTimes);

    //get modal content
    const modalId = cookMealModal.querySelector('.id');
    const modalCookId = cookMealModal.querySelector('.cookId');
    const modalName = cookMealModal.querySelector('.name');
    const modalPrice = cookMealModal.querySelector('.price');
    const modalCuisine = cookMealModal.querySelector('.cuisineType');
    const modalDescription = cookMealModal.querySelector('.description');
    const modalDietary = cookMealModal.querySelector('.dietaryType');
    const modalDietaryPreference = cookMealModal.querySelector('.dietaryPreference');
    const modalIngredients = cookMealModal.querySelector('.ingredients');
    const modalPortions = cookMealModal.querySelector('.portions');

    //address
    const modalAddress = cookMealModal.querySelector('.address');
    const modalStreetAddress = cookMealModal.querySelector('.streetAddress');
    const modalCityAddress = cookMealModal.querySelector('.cityAddress');
    const modalStateAddress = cookMealModal.querySelector('.stateAddress');
    const modalPostcodeAddress = cookMealModal.querySelector('.postcodeAddress');

    const displayPickup = document.getElementById('displayPickup');

    //parsing pickup time and date to string
    const parsePickupTime = JSON.parse(listingPickupTimes);
    console.log("after json parse: " + parsePickupTime);
    console.log("type after parse: " + typeof parsePickupTime);

    // const parsePickupTimeCharCode = String.fromCharCode(...parsePickupTime);
    // let parseTime = JSON.parse(parsePickupTimeCharCode);
    // parseTime = parseTime.slice(1, -1);
    // parseTime = parseTime.replace(/"/g, "");

    let timeList = parsePickupTime.toString().split(", ");
    console.log("final parse: " + timeList);

    //parse pickup dates
    const parsePickupDate = JSON.parse(listingPickupDate);
    // const parsePickupDateCharCode = String.fromCharCode(...parsePickupDate);

    //array
    // let parseDate = parsePickupDateCharCode.replace(/\[/g, "");
    // parseDate = parseDate.replace(/]/g, "");
    // parseDate = parseDate.replace(/"/g, "");
    // parseDate = parseDate.replace(/ /g, "");
    // //rid of all backslashes
    // parseDate = parseDate.replace(/\\/g, "");

    let dateList = parsePickupDate.toString().split(", ");
    console.log("pickup date list:" + dateList);


    //mutable element
    let pickupDateElement = document.getElementById('pickupDate');
    let pickupTimeElement = document.getElementById('pickupTime');

    //to remove tags when we click off
    displayPickup.innerHTML = "";

    /* Dynamically populate pickup date time */
    for (let i = 0; i < dateList.length; i++){
        //Div to display the date and time
        const createDivRow = document.createElement('div');
        createDivRow.className = "rowDateTime";

        //Delete button for the pickup date time
        const createDeleteBtn = document.createElement('button');
        createDeleteBtn.type = "button";
        createDeleteBtn.className = "deleteBtnSmall";
        createDeleteBtn.textContent = "⌫";

        displayPickup.appendChild(createDivRow);
        displayPickup.appendChild(createDeleteBtn);

        const createDateInput = document.createElement("input");
        createDateInput.className="inputDateTime";
        createDateInput.readOnly = true;
        createDateInput.type = "date";

        const createTimeInput = document.createElement("input");
        createTimeInput.className="inputDateTime";
        createTimeInput.readOnly = true;
        createTimeInput.type = "time";

        const date = dateList[i];
        const time = timeList[i];

        createDateInput.value=String(date);
        createTimeInput.value=String(time);

        createDivRow.appendChild(createDateInput);
        createDivRow.appendChild(createTimeInput);
        createDivRow.appendChild(createDeleteBtn);

            //event listener when the delete btn is clicked
            createDeleteBtn.addEventListener('click', (e) => {

                console.log("date list length: " + dateList.length);
                //cannot delete if only one pickup time
                if (dateList.length === 1 && timeList.length === 1){
                    alert("Must have at least one pickup date and time")

                }
                else {
                    //get parent element of the delete btn
                    const currDiv = e.target.parentElement;
                    const currDateTime = currDiv.children;

                    // element 0 = date, element 1 = time
                    const currDate = currDateTime.item(0).value;
                    //white space issue
                    const currTime = currDateTime.item(1).value.trim();

                    console.log("currTime:" + currTime);

                    const partOfDateList = dateList.includes(currDate);
                    const partOfTimeList = timeList.includes(currTime);

                    console.log("timeList:" + timeList);

                    console.log("curr date time: " + currDate + " " + currTime);
                    console.log("partOfDateList: " + partOfDateList);
                    console.log("partOfTimeList: " + partOfTimeList);

                    if (partOfDateList && partOfTimeList){
                        dateList = dateList.filter(cDate => cDate !== currDate);
                        timeList = timeList.filter(cTime => cTime !== currTime);

                        pickupDateElement.value = dateList.join(',');
                        pickupTimeElement.value = timeList.join(',');
                        console.log("updated dates: " + dateList);
                        console.log("updated times: " + timeList);
                        console.log("val removed: " + currDate + " " + currTime);
                        currDiv.remove();
                    }}
                })
    }

    //Dynamically create tags (UI) and retrieve from the database
    const addDateTimeBtn = document.getElementById("addPickup");
    const dateInput = document.getElementById("pickupDateInput");
    const timeInput = document.getElementById("pickupTimeInput");

    //restrict min date, if the month is over 2 digits then don't add 0, otherwise add it
    //as months start at 0, we have to add a +1
    const currMonth = parseInt(new Date().getMonth() + 1);
    if (currMonth > 9){
        const minDate =  new Date().getFullYear() + "-" + currMonth + "-" + new Date().getDate();
        dateInput.min = minDate;
    } else {
        const minDate =  new Date().getFullYear() + "-" + "0" +  currMonth + "-" + new Date().getDate();
        dateInput.min = minDate;
    }

    pickupDateElement.value = dateList.join(',');
    pickupTimeElement.value = timeList.join(',');

    //wait for button click
    addDateTimeBtn.addEventListener('click', () => {
        //Div to display the date and time
        const createDivRow = document.createElement('div');
        createDivRow.className = "rowDateTime";

        //Delete button for the pickup date time
        const createDeleteBtn = document.createElement('button');
        createDeleteBtn.type = "button";
        createDeleteBtn.className = "deleteBtnSmall";
        createDeleteBtn.textContent = "⌫";

        displayPickup.appendChild(createDivRow);

        const createDateInput = document.createElement("input");
        createDateInput.className="inputDateTime";
        createDateInput.readOnly = true;
        createDateInput.type = "date";

        const createTimeInput = document.createElement("input");
        createTimeInput.className="inputDateTime";
        createTimeInput.readOnly = true;
        createTimeInput.type = "time";

            if (dateInput.value !== "" && timeInput.value !== ""){
                const date = dateInput.value ;
                const time = timeInput.value.trim();
                console.log("curr time: " + time);

                createDateInput.value=String(date);
                createTimeInput.value=String(time);

                createDivRow.appendChild(createDateInput);
                createDivRow.appendChild(createTimeInput);
                createDivRow.appendChild(createDeleteBtn);
                dateList.push(dateInput.value);
                timeList.push(timeInput.value);
            }
            else {
                return;
            }
            pickupDateElement.value = dateList.join(',');
            pickupTimeElement.value = timeList.join(',');

            //reset input
            timeInput.value =null;
            dateInput.value = null;

        //if not saved but clicked remove button
        //event listener when the delete btn is clicked
        createDeleteBtn.addEventListener('click', (e) => {
            //get parent element of the delete btn
            const currDiv = e.target.parentElement;
            const currDateTime = currDiv.children;

            // element 0 = date, element 1 = time
            const currDate = currDateTime.item(0).value;
            //white space issue
            const currTime = currDateTime.item(1).value.trim();

            //console.log("currTime:" + currTime);
            const partOfDateList = dateList.includes(currDate);
            const partOfTimeList = timeList.includes(currTime);

            //console.log("timeList:" + timeList);
            //console.log("curr date time: " + currDate + " " + currTime);
            //console.log("partOfDateList: " + partOfDateList);
            //console.log("partOfTimeList: " + partOfTimeList);

            if (partOfDateList && partOfTimeList){
                dateList = dateList.filter(cDate => cDate !== currDate);
                timeList = timeList.filter(cTime => cTime !== currTime);

                pickupDateElement.value = dateList.join(',');
                pickupTimeElement.value = timeList.join(',');
                //console.log("updated dates: " + dateList);
                //console.log("updated times: " + timeList);
                //console.log("val removed: " + currDate + " " + currTime);
                currDiv.remove();
            }
        })

        }
    )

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
        //console.log("listing parse:" + newParse);
        //get it into a normal format and remove []
        const parseAgain = JSON.parse(newParse).slice(1, -1);
        const removeQuotes = parseAgain.replace(/"/g, "");
        const removeExtraSpaces = removeQuotes.replace(/ /g, "");
        //console.log("remove: " + removeExtraSpaces);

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
            //console.log("CurrDietaryType: " + i + " " + currDietaryType );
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


    //Dietary preferences

    const modalChecklistVegetarian = document.getElementById("VEGETARIAN");
    const modalChecklistVegan = document.getElementById("VEGAN");
    const modalChecklistKosher = document.getElementById("KOSHER");
    const modalChecklistHalal = document.getElementById("HALAL");
    const modalChecklistKeto = document.getElementById("KETO");
    const modalChecklistPaleo = document.getElementById("PALEO");

    try {
        //parses from json to string
        const parse = JSON.parse(listingDietaryPreference);
        const newParse = String.fromCharCode(...parse);
        //console.log("listing parse:" + newParse);
        //get it into a normal format and remove []
        const parseAgain = JSON.parse(newParse).slice(1, -1);
        const removeQuotes = parseAgain.replace(/"/g, "");
        const removeExtraSpaces = removeQuotes.replace(/ /g, "");
        //console.log("remove: " + removeExtraSpaces);

        //split into array
        const dietaryPreferenceList = removeExtraSpaces.split(",");

        modalDietaryPreference.textContent=removeExtraSpaces;

        //set all false
        modalChecklistVegetarian.checked=false;
        modalChecklistVegan.checked=false;
        modalChecklistKosher.checked=false;
        modalChecklistHalal.checked=false;
        modalChecklistKeto.checked=false;
        modalChecklistPaleo.checked=false;


        for (let i = 0; i < dietaryPreferenceList.length; i++) {
            const currDietaryPreference = dietaryPreferenceList[i];
            if (currDietaryPreference === "VEGETARIAN") {
                modalChecklistVegetarian.checked = true;
            }
            if (currDietaryPreference === "VEGAN") {
                modalChecklistVegan.checked = true;
            }
            if (currDietaryPreference === "KOSHER") {
                modalChecklistKosher.checked = true;
            }
            if (currDietaryPreference === "HALAL") {
                modalChecklistHalal.checked = true;
            }
            if (currDietaryPreference === "KETO") {
                modalChecklistKeto.checked = true;
            }
            if (currDietaryPreference === "PALEO"){
                modalChecklistPaleo.checked = true;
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
        //console.log("curr ingredient: " + ingredientsList);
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
            if (ingredientsList.length > 1){
                const currTag = e.target.textContent.trim();
                const index = ingredientsList.includes(currTag);
                //console.log("index of ignredient: " + index);
                ingredientsList = ingredientsList.filter(ingredient => ingredient !== currTag);
                ingredients.value = ingredientsList.join(', ');
                modalIngredients.value = ingredientsList.join(', ');
                //console.log("updatedIngredients: " + ingredientsList);
                //console.log("val removed: " + currTag);
                ingredients = ingredientsList;
                e.target.remove();
            } else {
                //so that it won't have no ingredients
                alert("Must have at least one ingredient");
            }
        })
    });

    // POSTING AND FORM
    const form = cookMealModal.querySelector("form");

    //get the csfr tokens
    const csrfToken = document.querySelector('input[name="_csrf"]').value;
    const csrfParam = document.querySelector('input[name="_csrf"]').getAttribute('name');

    form.action = `/api/listing/${listingId}?${csrfParam}=${csrfToken}`;
});

