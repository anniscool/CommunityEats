a concise guide covering:
- how to run the application
- overview of all features & how to use them
- any known limitations


## Run Using
```bash
mvn clean spring-boot:run     # run the application
```
You can access the H2 Database at: http://localhost:8080/h2-console

## All features & how to use them
## User Management
### Signup
1. Navigate to the Signup page using "Signup" tab on navigation bar
2. Enter a first name and last name
3. Enter an email (valid email must contain '@' symbol, and must end in '.com')
4. Enter an Australian phone number (must begin with 04 and contain 10 digits total)
5. Enter a strong password (strong = contains at least 1 uppercase letter, 1 lowercase letter, 1 number, 1 special character)
6. Choose either cook/buyer role
   i. if "cook" role is selected, enter an address for cook pickup.
7. Select "Agree" checkbox to agree to CommunityEats terms and services.
8. Click "Create my account"

### Login


### Cooks - Edit Profile
1. Navigate to the "Log in" page via navigation bar and enter details: username = "cook@test.com" and password = "password"
2. Click "Cook Profile" on navigation bar
3. Edit the address field: replace current address with "64 Zoo Lane"
4. Press "Save changes" on the bottom right of the page
5. Changes are saved. Open H2 database to confirm.

To delete a cook profile:
1. Navigate to the "Log in" page via navigation bar and enter details: username = "cook@test.com" and password = "password"
2. Click "Cook Profile" on navigation bar
3. Click "Deactivate my cook account" and confirm "Delete" in the popup.
4. Cook account is now deleted.


### Buyers - Edit Profile



## Meal Listings



## Ordering and Pickup
### View Current Orders
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Ensure that the Current Orders tab is selected (should be selected by default).
4. You can see the status of your current orders displayed in the tab.

### View Past Orders
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Ensure that the Order History tab is selected by clicking the tab.
4. You can view the past 10 orders you have placed and their status.

### Cancel an Order
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Ensure that the Current Orders tab is selected (should be selected by default).
4. Find your order and click the Cancel button.
5. Click the 'Cancel Order' button.
6. Upon cancellation, the order should disappear from your 'Current Orders' tab.

### Add a Meal To Cart
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. From the navigation bar, select 'Search Meals'.
4. Find your desired meal and click on it.
5. Then click 'Order Now'.
6. Enter your desired quantity, such that it is within the portions available.
7. Select your desired pickup time from the options available.
8. Click 'Confirm Order'.
9. Select 'My Cart' from the navigation bar.
10. Verify if the order has been added to the list.

### Checkout an Order (Place an Order)
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Select 'My Cart' from the navigation bar.
4. Click the 'Checkout All Items' button.
5. Provided that the meals are still available, you should land on the Buyer Dashboard page.
6. Verify that your order is in your 'Current Orders' tab.

### Remove an Item from your Cart
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Click on the 'My Cart' link in the navigation bar.
4. Find the item you want to remove and click the 'Remove' button.
5. The item should disappear from your Cart.


## Reviews and Ratings
### Delete Rating
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Click on the 'My Reviews' tab.
4. Find your desired review to delete and press the 'Delete Rating button'.
5. In the popup, again press the 'Delete Rating' button.
6. The rating should disappear, provided it was posted within the past week.

### Delete Review
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Click on the 'My Reviews' tab.
4. Find your desired review to delete and press the 'Delete Review button'.
5. In the popup, again press the 'Delete Review' button.
6. The rating should disappear, provided it was posted within the past week.


## Admin Tools
### View and Deactivate Users


### View and Delete Meal Listings
1. Navigate to the "Log in" page via navigation bar and enter details: username = "admin@test.com" and password = "password"
2. Click "Meal Listings" tab
3. All meal listings are viewable.
4. To delete a particular meal listing, e.g."Chicken Adobo" meal listing: 
5. Click "Delete Listing" button on the meal listing
6. Confirm "Ok" in popup
7. Meal listing is now deleted and under "Maria Santos" user, "Strikes" is updated to 1. [because "Chicken Adobo" meal listing belonged to Maria Santos, upon deletion, cook is striked for making an inappropriate listing].


## Dietary Preference Filters and Personalised Suggestions


## KNOWN LIMITATIONS