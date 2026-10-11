A Concise Guide Covering:
- how to run the application
- overview of all features & how to use them
- any known limitations


## Run Using
```bash
docker-compose build          # to build the docker images
docker-compose up             # starts the website and adminer
```
You can access Adminer to see the MySQL Database at: http://localhost:9000
```bash
System: MySQL / MariaDB
Server: mysql-db
Username: root
Password: rootpass            # (or as set by MYSQL_ROOT_PASSWORD in docker-compose.yml) NOTE: this is a development-only credential for local use.
Database: community_eats
```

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
1. Navigate to the Login page using the "Login" button in the navigation bar
2. Enter a valid email (e.g. "buyer@test.com")
3. Enter a valid password (e.g. "password")
4. Click "Login"
5. You should be redirected to Buyer Dashboard upon successful login

### Logout
1. Navigate to the Login page using the "Login" button in the navigation bar
2. Login in using valid credentials (e.g. username = "buyer@test.com", password = "password")
3. Click "Login"
4. You should be redirected to Buyer Dashboard upon successful login
5. Click on "Logout" button in navigation bar
6. You should be redirected to the Login page and should see a message on the screen saying that you have been logged out

### Cooks - Edit Profile
1. Navigate to the "Log in" page via navigation bar and enter details: username = "cook@test.com" and password = "password"
2. Click "Edit Cook Profile" on navigation bar
3. Edit the address field: replace current address with "64 Zoo Lane"
4. Press "Save changes" on the bottom right of the page
5. Changes are saved. Open H2 database to confirm.

To delete a cook profile:
1. Navigate to the "Log in" page via navigation bar and enter details: username = "cook@test.com" and password = "password"
2. Click "Cook Profile" on navigation bar
3. Click "Deactivate my cook account" and confirm "Delete" in the popup.
4. Cook account is now deleted.


### Buyers - Edit Profile
1. Navigate to the "Log in" page via navigation bar and enter valid details (e.g. username = "buyer@test.com", password = "password")
2. You should be redirected to Buyer Dashboard upon successful login
3. Click "Buyer Profile" in the navigation bar
4. Edit the name field (e.g. change from "Maria" to "Mary")
5. Click "Save Changes" at the bottom of the form
6. Changes are saved and should be visible in profile and should be reflected in the database.

To delete a buyer profile:
1. Navigate to the "Log in" page via navigation bar and enter valid details (e.g. username = "buyer@test.com", password = "password")
2. You should be redirected to Buyer Dashboard upon successful login
3. Click "Buyer Profile" in the navigation bar
4. Click "Deactivate my buyer account" and confirm "Delete" in the popup.
5. You should be redirected to the login page and the user should be deleted from the database


## Meal Listings
### Viewing meal listings 
1. Navigate to the 'search' page via navigation bar. All meal listings will be displayed as cards.
2. (Optional) Click the 'filter' button to filter for specific items, use the 'sort' button to sort results via desired sorting option, or use the search bar to find specific meal listing names. Click submit in order to apply filter/search/sorting options.
3. Click any meal listing card, and a modal will appear with all details for that meal listing. Click the 'Cook Details' button to view specific information about that meal listing's cook, and click the 'Reviews' button to view that meal listing's reviews.
4. If logged in as a buyer, on the bottom-right of the modal, there will be a button displayed allowing you to add the meal listing to your cart. 
5. Pagination is available towards the end of the searching page (for when there are more than 12 available meal listings). Click the pagination navigation buttons to move to another page and view more listings.


## Ordering and Pickup
### View Current Orders (As a Buyer)
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Ensure that the Current Orders tab is selected (should be selected by default).
4. You can see the status of your current orders displayed in the tab.

### View Past Orders (As a Buyer)
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Ensure that the Order History tab is selected by clicking the tab.
4. You can view the past 10 orders you have placed and their status.

### Cancel an Order (As a Buyer)
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Ensure that the Current Orders tab is selected (should be selected by default).
4. Find your order and click the Cancel button.
5. Click the 'Cancel Order' button.
6. Upon cancellation, the order should disappear from your 'Current Orders' tab.

### Add a Meal To Cart (Buyers only)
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

### Checkout an Order (Place an Order → Buyers only)
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Select 'My Cart' from the navigation bar.
4. Click the 'Checkout All Items' button.
5. Provided that the meals are still available, you should land on the Buyer Dashboard page.
6. Verify that your order is in your 'Current Orders' tab.

### Remove an Item from your Cart (Buyers only)
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Click on the 'My Cart' link in the navigation bar.
4. Find the item you want to remove and click the 'Remove' button.
5. The item should disappear from your Cart.


## Reviews and Ratings
### Delete Rating (For Buyers)
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "sylvia@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Click on the 'My Reviews' tab.
4. Find your desired review (for order 1009 with content 'The pork was delicious and the herbs added a lot of flavor.') to delete and press the 'Delete Rating button'.
5. In the popup, again press the 'Delete Rating' button.
6. The rating should disappear, provided it was posted within the past week.
Please note: currently only one of the pre-existing data meets this criterion, as shown above

### Delete Review (For Buyers)
#### Please note: This functionality has been merged into the update review functionality
1. Navigate to the 'Log in' page via the navigation bar and enter details: username = "buyer@test.com" and password = "password"
2. You should land on the Buyer Dashboard page.
3. Click on the 'My Reviews' tab.
4. Find your desired review to delete and press the 'Delete Review button'.
5. In the popup, again press the 'Delete Review' button.
6. The rating should disappear, provided it was posted within the past week.

### Viewing reviews and ratings of a meal listing 
1. Navigate to the 'search' page via the navigation bar. Click on a meal listing
2. In the header of the meal listing modal, click the 'reviews' button. Specific reviews/ratings for that meal listing will then appear.

## Admin Tools
### View and Deactivate Users
1. Navigate to the "Log in" page via navigation bar and enter valid details: username = "admin@test.com" and password = "password"
2. You should be redirected to Admin Dashboard upon successful login
3. Be default, you should be on the "Platform Users"
4. You should see all users on the platform or if there are no users you should see a message saying "No current users"
5. Click "Deactivate User" button on a user card and confirm in the popup
6. You should now see that the user is no longer visible


### View and Delete Meal Listings
1. Navigate to the "Log in" page via navigation bar and enter details: username = "admin@test.com" and password = "password"
2. Click "Meal Listings" tab
3. All meal listings are viewable.
4. To delete a particular meal listing, e.g. "Chicken Adobo" meal listing: 
5. Click "Delete Listing" button on the meal listing
6. Confirm "Ok" in popup
7. Meal listing is now deleted and under "Maria Santos" user, "Strikes" is updated to 1. (Because "Chicken Adobo" meal listing belonged to Maria Santos, upon deletion, a strike is applied to the cook for making an inappropriate listing)

### View and Delete Reviews
1. Navigate to the "Log in" page via navigation bar and enter details: username = "admin@test.com" and password = "password"
2. Click "Reviews" tab
3. All reviews are viewable.
4. Click "Delete Review" on a review card and confirm in the popup
5. The review should be deleted and if you navigate to the "Platform Users" tab, you should see that the buyer that left the review now has a strike

## Dietary Preference Filters
1. Navigate to the 'search meals' and click the 'Filters' button.
2. Dietary preference filters can be found alongside other filtering options. Select the desired filters and click 'Filter'
3. The page will reload, displaying the meal listings matching the entered filters.

## Personalised Recommendations
1. Personalised recommendations are viewable only to buyer accounts on the homepage (and therefore, found on the root page).
2. In order for buyer recommendations to be personalised, buyers must have previous order history. From there, the cuisine that the buyer buys most is calculated from previous order items.
3. The homepage will then display up to 4 meal listings that are of the same cuisine as the buyer's most bought cuisine.

## KNOWN LIMITATIONS
1. Currently, admin users are seeded in and to add more admin users you must seed them in. 