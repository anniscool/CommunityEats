a concise guide covering:
- how to run the application
- overview of all features & how to use them
- any known limitations


## Run Using
```bash
mvn clean spring-boot:run     # run the application
```
Alternatively, run via play button. Access on: http://localhost:8080/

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



## Reviews and Ratings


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