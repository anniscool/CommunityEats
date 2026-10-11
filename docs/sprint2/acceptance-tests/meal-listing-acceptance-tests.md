# Acceptance Tests for Meal Listing Epic
The structure of this file is: there is 1 table per user story, with the user story being the title just above the table. All acceptance tests covered under the meal listing epic can be found below.

## As a cook, I want to list my meals on my active menu page, so that buyers can browse and explore the different meal options I have to offer on my active menu.
| Step | Step Details                                                        | Expected Results                                                                   | Actual Results  | Pass/Fail  |
|------|---------------------------------------------------------------------|------------------------------------------------------------------------------------|-----------------|------------|
| 1    | Navigate to localhost:8080/login and log in as a "cook"             | Should be redirected to the cook dashboard                                         | As expected     | Pass       |
| 2    | Navigate to localhost:8080/cooklistings and click "Add new Listing" | Shows all cook listings                                                            | As expected     | Pass       |
| 3    | localhost:8080/listing pops up                                      | A listing form is shown                                                            | As expected     | Pass       |
| 4    | Enter listing required details                                      | Every required field is filled out                                                 | As expected     | Pass       |
| 5    | Submit the form                                                     | The form is submitted and the meal is added to the localhost:8080/cooklisting page | As expected     | Pass       |

## As a cook, I want to list the ingredients of my meals so that buyers are able to verify that the meal fits under their dietary restrictions.
| Step | Step Details                                                                                                   | Expected Results                            | Actual Results    | Pass/Fail     |
|------|----------------------------------------------------------------------------------------------------------------|---------------------------------------------|-------------------|---------------|
| 1    | Navigate to localhost:8080/login and log in as a "cook"                                                        | Should be redirected to the cook dashboard  | As expected       | Pass          |
| 2    | Navigate to localhost:8080/listing                                                                             | The listing form is shown                   | As expected       | Pass          |
| 3    | Under "ingredients", input an ingredient                                                                       | The input field is filled up                | As expected       | Pass          |
| 4    | Click "add" on the right hand side of the ingredients input box                                                | The ingredient is added as a tag            | As expected       | Pass          |
| 5    | Enter the rest of the form details, and the ingredients will be posted alongside the rest of the fields        | Listing is created                          | As expected       | Pass          |

## As a cook, I want to edit existing meal listings so that I can ensure meal listings are all up to date with the latest ingredient and serving size information.
| Step | Step Details                                             | Expected Results                               | Actual Results | Pass/Fail   |
|------|----------------------------------------------------------|------------------------------------------------|----------------|-------------|
| 1    | Navigate to localhost:8080/login and log in as a "cook"  | Should be redirected to the cook dashboard     | As expected    | Pass        |
| 2    | Navigate to localhost:8080/cooklisting                   | Redirected to the cook's menu                  | As expected    | Pass        |
| 3    | Click the edit button on the meal card                   | An edit form for the meal should appear        | As expected    | Pass        |
| 4    | Edit required fields                                     | Fields update                                  | As expected    | Pass        |
| 5    | Click submit                                             | The edit is submitted and the page is reloaded | As expected    | Pass        |

## As a cook, I want to delete my meal listings, so that buyers don't see items that I no longer sell.
| Step | Step Details                                             | Expected Results                              | Actual Results  | Pass/Fail      |
|------|----------------------------------------------------------|-----------------------------------------------|-----------------|----------------|
| 1    | Navigate to localhost:8080/login and log in as a "cook"  | Should be redirected to the cook dashboard    | As expected     | Pass           |
| 2    | Navigate to localhost:8080/cooklisting                   | Redirected to the cook's menu                 | As expected     | Pass           |
| 3    | Click the delete button on the meal card                 | A delete confirmation message should appear   | As expected     | Pass           |
| 4    | Click "Yes"                                              | The listing is deleted and the page reloads   | As expected     | Pass           |


## As a buyer, I want to view different meal listings so that I can decide on what meal I want to eat.
| Step   | Step Details                                                      | Expected Results                                                           | Actual Results  | Pass/Fail |
|--------|-------------------------------------------------------------------|----------------------------------------------------------------------------|-----------------|-----------|
| 1      | Navigate to localhost:8080                                        | Site should open on the homepage                                           | As expected     | Pass      |
| 2      | Navigate to localhost:8080/signup                                 | Signup form should be displayed                                            | As expected     | Pass      |
| 3      | Enter user details and signup as a buyer                          | Page should refresh, and user should land on localhost:8080/buyerDashboard | As expected     | Pass      |
| 4      | Navigate to localhost:8080/search by clicking on button in navbar | Page shoud refresh, showing different meal listing cards.                  | As expected     | Pass      |
| 5      | Click a meal listing card                                         | A modal should pop up with details about the meal listing.                 | As expected     | Pass      |

## As a buyer, I want to filter through the available meal listings by cuisine type, dietary restriction, location, and price so that I can narrow down the meal listing best suited for my needs.
| Step | Step Details                                          | Expected Results                                                                                                      | Actual Results | Pass/Fail |
|------|-------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------|----------------|-----------|
| 1    | After logging in, navigate to localhost:8080/search   | Site should open                                                                                                      | As expected    | Pass      |
| 2    | Enter input into the search input bar and press enter | Meal listings name/descriptions matching the search input should appear in the results section                        | As expected    | Pass      |
| 3    | Click the 'Filter Results' button                     | A filter box displaying the filter options should be displayed                                                        | As expected    | Pass      |
| 4    | Select a cuisine type from the dropdown               | The cuisine type should be displayed after clicking the dropdown option                                               | As expected    | Pass      |
| 5    | Select dietary restriction options                    | The dietary restrictions should be marked as 'selected' (through a checkbox)                                          | As expected    | Pass      |
| 6    | Enter a minimum and/or maximum price range            | The price should be able to be entered in the inputs.                                                                 | As expected    | Pass      |
| 7    | Select a suburb from the dropdown options             | The location should be displayed after clicking the dropdown option                                                   | As expected    | Pass      |
| 8    | Select a sorting option from the dropdown options     | The desired sort option should be displayed after clicking the dropdown option                                        | As expected    | Pass      |
| 9    | Click the 'Filter/Sort Results' button                | The search page should refresh and show the meal listings that match the filters, sorted via the user's desired sort. | As expected    | Pass      |

## As a buyer, I want to view the ingredients of the meals so that the meals I order meet my dietary requirements.
| Step | Step Details                                        | Expected Results                                      | Actual Results | Pass/Fail |
|------|-----------------------------------------------------|-------------------------------------------------------|----------------|-----------|
| 1    | After logging in, navigate to localhost:8080/search | Site should open                                      | As expected    | Pass      |
| 2    | Click on a meal listing card                        | Meal modal should open                                | As expected    | Pass      |
| 3    | Read ingredients of that meal listing               | Ingredients should be present in modal                | As expected    | Pass      |
| 4    | Read dietary restriction tags of that meal listing  | Dietaray restriction notes should be present in modal | As expected    | Pass      |



[//]: # (SPRINT 2 ACCEPTANCE TESTS)
## As a buyer, I want to be able to filter meal listings by my dietary preferences, so that I can analyse what meals match my dietary preferences.
| Step | Step Details                                         | Expected Results                                                      | Actual Results | Pass/Fail |
|------|------------------------------------------------------|-----------------------------------------------------------------------|----------------|-----------|
| 1    | Navigate to localhost:8080/search                    | Site should open                                                      | As expected    | Pass      |
| 2    | Click the 'filters' button                           | A filter popup should open                                            | As expected    | Pass      |
| 3    | Choose a dietary preference filter (eg: vegetarian)  | After clicking a specific option, it should be marked as selected     | As expected    | Pass      |
| 4    | Click the 'filter results' button                    | Page should refresh and show filtered results                         | As expected    | Pass      |
| 4    | View meal listing results by clicking on a meal card | The meal listing should match the user's requested dietary preference | As expected    | Pass      |

## As a buyer I want to be able to see personalised meal recommendations so that I can find meal listings I like faster.
| Step | Step Details                                                                  | Expected Results                                                                             | Actual Results | Pass/Fail |
|------|-------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Add a meal listing of cuisine type X (eg: Vietnamese), and checkout the order | The order should appear on the buyer dashboard                                               | As expected    | Pass      |
| 2    | Click on the CommuntiyEats logo on the top-left of the navigation bar         | The page should direct to the index/home page                                                | As expected    | Pass      |
| 3    | Scroll down until the 'Recommended Listings' section is visible               | The page should display up to 4 listings of cuisine X                                        | As expected    | Pass      |
| 4    | Clik on a listing                                                             | A modal should appear with details of the listing, allowing the user to add it to their cart | As expected    | Pass      |