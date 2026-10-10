//note: if we need more javascript then lets create different files

//functions used for search.html - this hides/shows the filter popup
function hideFilter() {
    let filter = document.getElementById("filter");
    filter.classList.toggle("hidden");
}

//function: this updates the meal modal content dynamically for the search.html page.
//reference: https://getbootstrap.com/docs/5.0/components/modal/#varying-modal-content
const mealModal = document.getElementById("mealModal");
const checkoutSidebar = document.getElementById("offcanvasRight");

if (mealModal && checkoutSidebar) {

    mealModal.addEventListener('show.bs.modal', function (event) {

        //get the values to from the listing
        const listingID = event.relatedTarget.getAttribute("data-bs-id");
        console.log("listing id: " + listingID);

        //if the admin delete button exists on this page, hook it up to this listing's id
        const deleteForm = document.getElementById('deleteListingForm');
        if (deleteForm) {
            deleteForm.action = '/admin/listing/delete/' + listingID;
        }

        const listingName = event.relatedTarget.getAttribute('data-bs-name');
        console.log("listing name: " + listingName);
        const listingPrice = parseFloat(event.relatedTarget.getAttribute('data-bs-price'));
        console.log("listing price: " + listingPrice);
        const listingCuisine = event.relatedTarget.getAttribute('data-bs-cuisine');
        console.log("listing cuisine: " + listingCuisine);
        const listingDescription = event.relatedTarget.getAttribute('data-bs-description');
        console.log("listing description: " + listingDescription);

        //get listingDietary as an array. first remove json brackets at start and end. then split
        let listingDietary = event.relatedTarget.getAttribute('data-bs-dietary').slice(1, -1);
        listingDietary = listingDietary.split(',');
        console.log("listing dietary: " + listingDietary);

        let listingDietaryPref = event.relatedTarget.getAttribute('data-bs-dietaryPref').slice(1, -1);
        listingDietaryPref = listingDietaryPref.split(',');
        console.log("listing dietary: " + listingDietaryPref);

        const listingIngredients = event.relatedTarget.getAttribute('data-bs-ingredients');
        console.log("listing ingredients: " + listingIngredients);
        const listingPortions = event.relatedTarget.getAttribute('data-bs-portions');
        console.log("listing portions: " + listingPortions);
        const listingPickupDate = event.relatedTarget.getAttribute("data-bs-pickupDate");
        console.log("listing pickupDate: " + listingPickupDate);

        const listingImg = event.relatedTarget.getAttribute("data-bs-image");
        console.log("listing img: " + listingImg);
        const listingPickupTimes = event.relatedTarget.getAttribute("data-bs-pickupTimes");
        console.log("listing pickupTimes: " + listingPickupTimes);
        const listingMealRating = event.relatedTarget.getAttribute("data-bs-mealRating");
        console.log("listing meal: " + listingMealRating);

        //address stuff
        const listingStreetAddress = event.relatedTarget.getAttribute("data-bs-streetAddress");
        console.log("listing streetAddress: " + listingStreetAddress);
        const listingCityAddress = event.relatedTarget.getAttribute("data-bs-cityAddress");
        console.log("listing city: " + listingCityAddress);
        const listingStateAddress = event.relatedTarget.getAttribute("data-bs-stateAddress");
        console.log("listing state: " + listingStateAddress);
        const listingPostcodeAddress = event.relatedTarget.getAttribute("data-bs-postcodeAddress");
        console.log("listing postcode: " + listingPostcodeAddress);

        //cook information
        const cookFirstName = event.relatedTarget.getAttribute("data-bs-cookFirstName");
        console.log("cookFirstName: " + cookFirstName);
        const cookLastName = event.relatedTarget.getAttribute("data-bs-cookLastName");
        console.log("cookLastName: " + cookLastName);
        const cookBio = event.relatedTarget.getAttribute("data-bs-cookBio") == null ? "No bio provided" : event.relatedTarget.getAttribute("data-bs-cookBio");
        console.log("the bio is: " + cookBio);
        const cookCuisines = event.relatedTarget.getAttribute("data-bs-cookCuisines") == null ? "" : event.relatedTarget.getAttribute("data-bs-cookCuisines").replace(/[\["\]\\]/g, "");
        console.log("cookCuisines: " + cookCuisines);
        const cookRating = event.relatedTarget.getAttribute("data-bs-cookRating") === -1 ? 0 : event.relatedTarget.getAttribute("data-bs-cookRating");
        console.log("cookRating: " + cookRating);
        const cookId = event.relatedTarget.getAttribute("data-bs-cookId");
        console.log("cook id is ", cookId);
        //console.log(listingIngredients);

        //get modal content
        const modalName = mealModal.querySelector('.name');
        const modalPrice = mealModal.querySelector('.price');
        const modalCuisine = mealModal.querySelector('.cuisine');
        const modalDescription = mealModal.querySelector('.description');
        const modalDietary = mealModal.querySelector('.dietary');
        const modalDietaryPref = mealModal.querySelector('.dietaryPref');
        const modalIngredients = mealModal.querySelector('.ingredients');
        const modalAddress = mealModal.querySelector('.address');
        const modalPortions = mealModal.querySelector('.portions');
        const modalPickupDate = mealModal.querySelector('.pickupDate');
        const modalCookName = mealModal.querySelector('.cookName');
        const modalCookBio = mealModal.querySelector('.cookBio');
        const modalCookRating = mealModal.querySelector('.cookRating');
        const modalCookCuisines = mealModal.querySelector(".cookCuisines");
        const modalPickupTimes = mealModal.querySelector('.pickupTimes');
        const modalMealRating = mealModal.querySelector('.mealRating');
        const modalMealRating2 = mealModal.querySelector('.mealRating2');
        const modalNumReviews = mealModal.querySelector('.numReviews');

        //to reset when click off modal
        displayPickup.innerHTML ="";

        //parse date and time, i'm not sure of a better method because at the moment this is hardcoded -- anna
        let parseDate = JSON.parse(listingPickupDate);
        console.log(typeof parseDate);
        console.log("after json.parse: " + parseDate);
        // parseDate = String.fromCharCode(...parseDate);
        // console.log("initial parse: " + parseDate);
        // //array
        // parseDate = parseDate.replace(/\[/g, "");
        // parseDate = parseDate.replace(/]/g, "");
        // parseDate = parseDate.replace(/"/g, "");
        // parseDate = parseDate.replace(/ /g, "");
        // //rid of all backslashes
        // parseDate = parseDate.replace(/\\/g, "");
        let dateList = parseDate;
        console.log(typeof dateList[0]);
        console.log("the first item in dateList is: " + dateList[0]);
        dateList = dateList[0].toString().split(",");
        console.log("this is after the split: " + dateList);
        let parseTime = listingPickupTimes.slice(1, -1);
        let timeList = parseTime.split(",");
        console.log("dates: " + dateList);

        //update modal content
        modalName.textContent=listingName;
        modalPrice.textContent="Cost per serve: $" + listingPrice.toFixed(2);
        modalCuisine.textContent=listingCuisine;
        modalDescription.textContent=listingDescription;

        modalIngredients.textContent=listingIngredients.slice(1, -1);
        modalAddress.textContent= listingStreetAddress + ", " + listingCityAddress + " " + listingPostcodeAddress + ", " + listingStateAddress;
        modalPortions.textContent=listingPortions;

        if (listingMealRating !== "-1.0") {
            modalMealRating.textContent = listingMealRating;
            modalMealRating2.textContent = listingMealRating;
        }
        else {
            modalMealRating.textContent = "0";
            modalMealRating2.textContent = "0";
        }

        //pickup times list per index
        for (let i = 0; i < dateList.length;i++) {

            const displayPickup = document.getElementById("displayPickup");
            const createDateTime = document.createElement("p");
            //parse to dd/mm/yy format
            let currDate = new Date(dateList[i]);
            createDateTime.textContent = currDate.toLocaleDateString() + " " + timeList[i];
            displayPickup.appendChild(createDateTime);
        }

        //update image
        const modalImage = document.getElementById("listingImage");
        modalImage.src = listingImg;

        //update cook information in modal
        modalCookName.textContent = cookFirstName + ' ' + cookLastName;
        modalCookBio.textContent = cookBio;
        modalCookRating.textContent = cookRating;
        modalCookCuisines.textContent = cookCuisines;

        //update dietary type - remove previous children if another modal was opened
        modalDietary.replaceChildren();
        for (let i = 0 ; i < listingDietary.length; i++) {
            let dietaryTag = document.createElement("p");

            //style the tag and add the text content
            dietaryTag.className = 'tag d-inline-block me-1';
            dietaryTag.textContent = listingDietary[i];
            //console.log("dietary type is " + listingDietary[i]);

                //add it to dom
                modalDietary.appendChild(dietaryTag);
        }
        //spring 2 extension: dietary preferences
        modalDietaryPref.replaceChildren();
        for (let i = 0 ; i < listingDietaryPref.length; i++) {
            if (listingDietaryPref[i] !== "") {
                let dietaryPrefTag = document.createElement("p");

                dietaryPrefTag.className = 'tag d-inline-block me-1';
                dietaryPrefTag.textContent = listingDietaryPref[i];
                modalDietaryPref.appendChild(dietaryPrefTag);
            }
            else if (listingDietaryPref[0] === "") {
                modalDietaryPref.textContent = "This listing meets no dietary preferences.";
            }
        }

        //sprint 2: dealing with reviews ----------------------------------------------------------
        let reviews = event.relatedTarget.getAttribute("data-bs-reviews");
        const modalReviews = mealModal.querySelector('.reviews');


        modalReviews.replaceChildren("There are no reviews for this meal listing.");
        modalNumReviews.textContent= "(0)"; //erase previous review text -- this'll be visible if no reviews.

        //console.log("reviews is " + reviews);
        //if theres reviews, only then should content be changed
        if (reviews !== null) {
            modalReviews.replaceChildren();
            //reviews = reviews.slice(1, -1);
            //console.log("reviews is "+ reviews);
            reviews = JSON.parse(reviews); //parse json into object so can be used for array

            //make one big div
            let bigReviewDiv = document.createElement("div");
            bigReviewDiv.className = "bigReviewDiv";
            //make top div with overall rating + number of reviews + stars

            //create each review here. also count number so it can be displayed
            let numReviews = 0;
            for (const item of reviews) {
                let review = document.createElement("div");
                review.className = "eachReview d-flex";

                let leftDiv = document.createElement("div");
                leftDiv.className = "reviewInfo pe-5";
                let reviewName = document.createElement("p");
                reviewName.className = "label";
                reviewName.textContent = item.buyerFirstName + " " + item.buyerLastName;

                let reviewDate = document.createElement("p");
                reviewDate.className = "fs-6";
                reviewDate.textContent = item.datePosted;

                leftDiv.appendChild(reviewName);
                leftDiv.appendChild(reviewDate);

                //let reviewStarP = document.createElement("p");
                let rightDiv = document.createElement("div");
                let reviewStars = document.createElement("p");
                reviewStars.className="star-rating";
                reviewStars.style.setProperty("--rating", item.rating);
                //reviewStarP.appendChild(reviewStars);

                let reviewText = document.createElement("p");
                reviewText.textContent = item.review;

                rightDiv.appendChild(reviewStars);
                rightDiv.appendChild(reviewText);

                review.appendChild(leftDiv);
                review.appendChild(rightDiv);
                bigReviewDiv.appendChild(review);

                numReviews++;
                modalNumReviews.textContent= "(" + numReviews + ")";
            }
            modalReviews.appendChild(bigReviewDiv);  //add all the stuff to dom
        }

        //update the meal's star rating review value
        const mealStarRating = document.getElementById("starRating");
        mealStarRating.style.setProperty("--rating", listingMealRating);

        //update the cook's star rating
        const cookStarRating = document.getElementById("cookStarRating");
        cookStarRating.style.setProperty("--rating", cookRating);

        //update cook's public profile link
        const cookProfileLink = document.getElementById("cookProfileLink");
        cookProfileLink.setAttribute("href", "/cookProfile/view/" + cookId);

    // ananya's checkout stuff ---------------------------------------------------------

        // set up the checkout sidebar with all the necessary details
        const mealName = checkoutSidebar.querySelector('.name');
        const mealID = checkoutSidebar.querySelector('.mealID');
        const buyerID = checkoutSidebar.querySelector('.buyerID');
        const mealCost = checkoutSidebar.querySelector('.cost');
        const unitPrice = checkoutSidebar.querySelector('.unitPrice');
        const id = checkoutSidebar.querySelector('.id');
        const selectedTime = checkoutSidebar.querySelector('.selectedTime');
        const selectedDate = checkoutSidebar.querySelector('#pickDate');
        const totalPrice = checkoutSidebar.querySelector('.totalPrice');
        const orderQuantity = checkoutSidebar.querySelector('.orderQuantity');
        const dtPickup = checkoutSidebar.querySelector('.dtPickup');
        const itemName = checkoutSidebar.querySelector('.itemName');

        // const pickupTimes = listingPickupTimes.slice(1, -1).split(", ");
        // //console.log(listingPickupDate);
        // const pickupDates = listingPickupDate.slice(1, -1).split(", ");
        // const timeSelect = checkoutSidebar.querySelector('.timePickupSelect');
        // const dateSelect = checkoutSidebar.querySelector('.datePickupSelect');

        const pickupSelect = checkoutSidebar.querySelector('.pickupSelect');


        // date time select
        pickupSelect.replaceChildren();
        for (let i = 0; i < dateList.length; i++) {
            let option = document.createElement("option");
            //parse to dd/mm/yy format
            let currDate = new Date(dateList[i]);
            option.textContent = currDate.toLocaleDateString() + " " + timeList[i];
            option.value = dateList[i] + " " + timeList[i];
            pickupSelect.appendChild(option);
        }

        // get rid of the old times for the previous listing
        // timeSelect.replaceChildren();
        // // dynamically populate with the times for this listing
        // pickupTimes.forEach(time => {
        //     let option = document.createElement("option");
        //     option.value = time;
        //     option.textContent = time;
        //     timeSelect.appendChild(option);
        // })
        //
        // //selectedDate.valueAsDate = new Date(listingPickupDate);
        // // get rid of the old dates for the previous listing
        // dateSelect.replaceChildren();
        // // dynamically populate with the dates for this listing
        // listingPickupDate.forEach(date => {
        //     let option = document.createElement("option");
        //     option.value = date;
        //     option.textContent = date;
        //     dateSelect.appendChild(option);
        // })

        // set up the quantity being ordered
        orderQuantity.value = 1;
        // define the max to be the listing portions
        orderQuantity.setAttribute("max", listingPortions);
        // reflect the quantity in the total price
        totalPrice.value = listingPrice * orderQuantity.value;
       // console.log("the total price is " + totalPrice.value);


        // hardcoded / set values
        buyerID.value = 2;                          // changed later in the controller
        mealID.value = parseInt(listingID);         // set the mealID
        id.value = BigInt(123456789);         // mock set the order item id
        unitPrice.value = listingPrice;
        // console.log("the unit price is " + unitPrice.value);
        // console.log("the type of unit price is " + typeof unitPrice.value);
        // console.log("the value of id is " + id.value);
        // console.log("meal Id on checkout: " + mealID.value);


        mealName.textContent = listingName;
        mealName.value = listingName;
        itemName.value = listingName;
        console.log(itemName.value);
        mealCost.textContent = "Cost per serve: $" + String(listingPrice.toFixed(2));

        dtPickup.value = pickupSelect.value;
        // selectedTime.value = String(pickupSelect.value).split(" ").at(1);
        // selectedDate.value = String(pickupSelect.value).split(" ").at(0);

        // console.log("the selected time is " + selectedTime.value);
        // console.log("the selected date is " + selectedDate.value);

        // update the pickup combo selected
        pickupSelect.addEventListener("change", function () {
            // selectedTime.value = String(pickupSelect.value).split(" ").at(1);
            // selectedDate.value = String(pickupSelect.value).split(" ").at(0);
            // selectedTime.value = timeList[pickupSelect.value];
            // selectedDate.value = dateList[pickupSelect.value];

            dtPickup.value = pickupSelect.value;

            // console.log("the selected time has changed to " + selectedTime.value);
            // console.log("the selected date has changed to " + selectedDate.value);
        })

        // timeSelect.addEventListener("change", function () {
        //     selectedTime.value = timeSelect.value;
        //     console.log("the selected time element is updated to " + selectedTime.value);
        // })
        //
        // dateSelect.addEventListener("change", function () {
        //     selectedDate.value = dateSelect.value;
        //     console.log("the selected date element is updated to " + selectedDate.value);
        // })

        // updates the total price each time the quantity changes
        orderQuantity.addEventListener("change", (e) => {

            // validation to make sure the field cannot be submitted blank
            console.log("order quantity value is: '" + orderQuantity.value + "'");
            if (!orderQuantity.value) {
                orderQuantity.value = 1;
            }

            totalPrice.value = listingPrice * orderQuantity.value;
            //console.log("the total price is updated to: " + totalPrice.value);
        })

        // get the CSRF tokens
        const csrfToken = document.querySelector('input[name="_csrf"]').value;
        const csrfParam = document.querySelector('input[name="_csrf"]').getAttribute('name');

        // submit the form
        const form = mealModal.querySelector('#cart');
        if (form) {
            form.action = `/buyerDashboard/order/cart/new?${csrfParam}=${csrfToken}`;
        }

    });
}