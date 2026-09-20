# TEST RESULTS
- Both the acceptance tests and unit test summaries can be found in this file.
- Please scroll further down to see pass/fail logs and results of unit tests. 

### Acceptance tests
- Acceptance tests for the 7 user stories covered under the meal listing epic can be found in [meal-listing-acceptance-tests.md](meal-listing-acceptance-tests.md)
- Acceptance tests for user stories covered under user management epic can be found in [user-management-acceptance-tests.md](user-management-acceptance-tests.md)
- Acceptance tests for user stories covered under order pickup epic can be found in [order-pickup-acceptance-tests.md](order-pickup-acceptance-tests.md)


## UNIT/INTEGRATION TESTS
Screenshots of the test pass/fail log are present below. Any failing tests will have notes attached.

### All Tests
These are all test results from all the below subcategories, run via the command 'mvn clean test'.
[insert image here]

### TEMPLATE: insert test file name here
!(alt text)[../image/image_name_here.png]

<br>

###  Meal Listings: ApiController Tests (Create, Update, Delete Meal Listings)
An image demonstrating the log for the integration tests (listingApiController) can be found below. All test cases pass as of 20/09/2026.
![listingApiControllerIntegrationTesting.png](../images/listingApiControllerIntegrationTesting.png)
<br>

###  Meal Listings: Controller Tests (reading, searching/filtering/sorting meal listings)
An image demonstrating the log for the above reading/searching meal listing tests (ListingController) can be found below. All test cases pass as of 18/09/2026
![ListingController test log](../images/listing_controller_hannah_tests.png)

<br>

###  Meal Listings (retrieving/reading meal listings, searching/filtering/sorting meal listings): Repository Tests
An image demonstrating the log for the above reading/searching meal listing tests (ListingRepositoryImpl) can be found below. All test cases pass as of 18/09/2026.
![ListingRepostiory test log](../images/listingRepositoryImpl_reading_meal_listings_tests_hannah.png)

### Meal Listings (retrieving meal listing details)
An image demonstrating the log for the tests testing javascript in main.js (for searching/retrieving meal listing details) can be found below.
![FrontendSearchTest.java test log](../images/searchfrontendtests-results.png)

### User Management: Controller tests (sign up, login, cookProfile, and buyerProfile)
Sign up controller test: (signUpControllerTest.java)
![img.png](../images/signUpControllerTestsScreenshot.png)

Cook profile controller test: (cookProfileControllerTest.java)
![img.png](../images/cookProfileControllerTestScreenshot.png)

Login Controller test: (loginControllerTest.java)
![Login Controller Test](../images/LoginControllerTest.png)

Buyer Profile Controller Test: (buyerProfileControllerTests.java)
![Buyer Profile Controller Test](../images/BuyerProfileControllerTests.png)

### User Management: Repository tests 
User repository tests: (userRepositoryTest.java)
![img.png](../images/userRepoTestsScreenshot.png)

User Details Service test: (UserDetailsServiceImplTest.java)
![User Details Service Test](../images/UserDetailsServiceImplTest.png)

Returning user repository tests: (returningUserRepositoryTest.java)
![Should Find User Test](../images/ReturningUserRepoTest_ShouldFindUser.png)
![Should Update Buyer Profile Test](../images/ReturningUserRepoTest_ShouldUpdateBuyerProfile.png)

### Order and Pickup: Buyer Dashboard Controller Tests
![../images/BuyerDashControllerTest.png](../images/BuyerDashControllerTest.png)

### Order and Pickup: Buyer Dashboard Repository Tests
![../images/BuyerDashRepoTest.png](../images/BuyerDashRepoTest.png)
Please note: when the whole file is run, or when run through the command line, the tests are shown to fail. However, the tests pass when run individually.

### Order and Pickup: Cook Dashboard Repository Tests
![CookDashboardRepositoryTests.java](../images/cookDashboardRepositoryTestResults.png)

### Order and Pickup: Cook Dashboard Controller Tests
![CookDashboardControllerTests.java](../images/cookDashboardControllerTestResults.png)