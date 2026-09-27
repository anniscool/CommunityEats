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
        const listingPrice = parseFloat(event.relatedTarget.getAttribute('data-bs-price'));
        const listingCuisine = event.relatedTarget.getAttribute('data-bs-cuisine');
        const listingDescription = event.relatedTarget.getAttribute('data-bs-description');

        //get listingDietary as an array. first remove json brackets at start and end. then split
        let listingDietary = event.relatedTarget.getAttribute('data-bs-dietary').slice(1, -1);
        listingDietary = listingDietary.split(',');
        //console.log("listing dietary array is " + listingDietary);

        const listingIngredients = event.relatedTarget.getAttribute('data-bs-ingredients');
        const listingPortions = event.relatedTarget.getAttribute('data-bs-portions');
        const listingPickupDate = event.relatedTarget.getAttribute("data-bs-pickupDate");
        const listingImg = event.relatedTarget.getAttribute("data-bs-image");
        const listingPickupTimes = event.relatedTarget.getAttribute("data-bs-pickupTimes");
        const listingMealRating = event.relatedTarget.getAttribute("data-bs-mealRating");

        //address stuff
        const listingStreetAddress = event.relatedTarget.getAttribute("data-bs-streetAddress");
        const listingCityAddress = event.relatedTarget.getAttribute("data-bs-cityAddress");
        const listingStateAddress = event.relatedTarget.getAttribute("data-bs-stateAddress");
        const listingPostcodeAddress = event.relatedTarget.getAttribute("data-bs-postcodeAddress");

        //cook information
        const cookFirstName = event.relatedTarget.getAttribute("data-bs-cookFirstName");
        const cookLastName = event.relatedTarget.getAttribute("data-bs-cookLastName");
        const cookBio = event.relatedTarget.getAttribute("data-bs-cookBio");
        const cookCuisines = event.relatedTarget.getAttribute("data-bs-cookCuisines");
        const cookRating = event.relatedTarget.getAttribute("data-bs-cookRating");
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
    parseDate = String.fromCharCode(...parseDate);
    //array
    parseDate = parseDate.replace(/\[/g, "");
    parseDate = parseDate.replace(/]/g, "");
    parseDate = parseDate.replace(/"/g, "");
    parseDate = parseDate.replace(/ /g, "");
    //rid of all backslashes
    parseDate = parseDate.replace(/\\/g, "");
    let dateList = parseDate.split(",");
    let parseTime = listingPickupTimes.slice(1, -1);
    let timeList = parseTime.split(",");
    console.log("timeList: " + timeList);

        //update modal content
    modalName.textContent=listingName;
    modalPrice.textContent="Cost per serve: $" + listingPrice.toFixed(2);
    modalCuisine.textContent=listingCuisine;
    modalDescription.textContent=listingDescription;
    //modalDietary.textContent=listingDietary;
    //Console.log("ingredients " + listingIngredients);
    modalIngredients.textContent=listingIngredients.slice(1, -1);
    modalAddress.textContent= listingStreetAddress + ", " + listingCityAddress + " " + listingPostcodeAddress + ", " + listingStateAddress;
    modalPortions.textContent=listingPortions;
    //modalPickupDate.textContent=listingPickupDate;
    //modalPickupTimes.textContent=listingPickupTimes.slice(1, -1);
    modalMealRating.textContent=listingMealRating;
    modalMealRating2.textContent=listingMealRating;

    //pickup times list per index
    for (let i = 0; i < dateList.length;i++){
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

    //update dietary type
    //remove previous children if another modal was opened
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

    //sprint 2: dealing with reviews
    let reviews = event.relatedTarget.getAttribute("data-bs-reviews");
    const modalReviews = mealModal.querySelector('.reviews');


    modalReviews.replaceChildren("There are no reviews for this meal listing.");
    modalNumReviews.textContent= "(0)"; //erase previous review text -- this'll be visible if no reviews.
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

    // ananya's checkout stuff ---------------------------------------------------------

    // set up the checkout sidebar
    const mealName = checkoutSidebar.querySelector('.name');
    const mealID = checkoutSidebar.querySelector('.mealID');
    const buyerID = checkoutSidebar.querySelector('.buyerID');
    const mealCost = checkoutSidebar.querySelector('.cost');
    const id = checkoutSidebar.querySelector('.id');
    const selectedTime = checkoutSidebar.querySelector('.selectedTime');
    const totalPrice = checkoutSidebar.querySelector('.totalPrice');
    const orderQuantity = checkoutSidebar.querySelector('.orderQuantity');

        const pickupTimes = listingPickupTimes.slice(1, -1).split(", ");
        const selectDropdown = checkoutSidebar.querySelector('.form-select');

        // get rid of the old times for the previous listing
        selectDropdown.replaceChildren();
        // dynamically populate with the times for this listing
        pickupTimes.forEach(time => {
            let option = document.createElement("option");
            option.value = time;
            option.textContent = time;
            selectDropdown.appendChild(option);
        })

        orderQuantity.value = 1;
        totalPrice.value = listingPrice * orderQuantity.value;
        console.log("the total price is " + totalPrice.value);


        // change hardcoded values in the controller
        buyerID.value = 2;
        mealID.value = parseInt(listingID);
        console.log("meal Id on checkout: " + mealID);
        mealName.textContent = listingName;
        mealCost.textContent = "Cost per serve: $" + String(listingPrice.toFixed(2));
        id.value = BigInt(123456789);                             // this is the mock order id which must be a long in Java
        selectedTime.value = selectDropdown.value;
        console.log("the value of id is " + id.value);
        console.log("the selected time is " + selectDropdown.value);

    selectDropdown.addEventListener("change", function () {
        selectedTime.value=selectDropdown.value;
        //console.log("the selected time element is updated to " + selectedTime.value);
    })

    orderQuantity.addEventListener("change", (e) => {
        totalPrice.value = listingPrice * orderQuantity.value;
        //console.log("the total price is updated to: " + totalPrice.value);
    })

        //get the csfr tokens
        const csrfToken = document.querySelector('input[name="_csrf"]').value;
        const csrfParam = document.querySelector('input[name="_csrf"]').getAttribute('name');

        // submit the form
        const form = mealModal.querySelector('#checkout');
        if (form) {
            form.action = `/buyerDashboard/order/new?${csrfParam}=${csrfToken}`;
        }

    });
}