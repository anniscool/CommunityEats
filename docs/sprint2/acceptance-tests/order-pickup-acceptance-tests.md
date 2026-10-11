# Acceptance Tests for Order Pickup Epic
The structure of this file is: there is 1 table per user story, with the user story being the title just above the table. All acceptance tests covered under the order pickup epic can be found below.


## User Story: As a buyer I want to be able to view my order history so that I can revisit previous orders that I have made.
### Scenario 1: No Previous Orders Placed
| Step | Step Details                                                | Expected Results                                                | Actual Result                                                 | Pass / Fail |
|------|-------------------------------------------------------------|-----------------------------------------------------------------|---------------------------------------------------------------|-------------|
| 1    | Navigate to http://localhost:8080                           | Site should open on homepage                                    | Site opened to homepage                                       | PASS        |
| 2    | Sign up for a buyer account at http://localhost:8080/signup | Land on the Login page                                          | Land on the Login page                                        | PASS        |
| 3    | Enter the same details you signed up with                   | Land on the Buyer Dashboard page                                | Land on the Buyer Dashboard page                              | PASS        | 
| 4    | Click the Order History tab                                 | Error message displays saying that there are no previous orders | The message displays saying that there are no previous orders | PASS        |

### Scenario 2: Previous orders have been placed
| Step  | Step Details                                                                                            | Expected Results                         | Actual Results                    | Pass/Fail |
|-------|---------------------------------------------------------------------------------------------------------|------------------------------------------|-----------------------------------|-----------|
| 1     | Navigate to http://localhost:8080                                                                       | Site should open on homepage             | Site opened to homepage           | PASS      |
| 2     | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard              | Land on the buyer dashboard       | PASS      |
| 3     | Click the Order History tab                                                                             | View a message saying no previous orders | Message saying no previous orders | PASS      |


## User Story: As a buyer, I want to view the status of my orders so that I can collect my meal later or arrange alternatives.
## Scenarios 1-3
| Step  | Step Details                                                                                            | Expected Results                                                      | Actual Results                                   | Pass/Fail |
|-------|---------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------|--------------------------------------------------|-----------|
| 1     | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                          | Site opened to homepage                          | PASS      |
| 2     | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                           | Land on the buyer dashboard                      | PASS      |
| 3     | Make sure you are on the Current Orders tab                                                             | See the status of your current orders in the tag next to the order ID | See order status in the tag next to the Order ID | PASS      |


## User Story: As a buyer, I want to add an order to my cart so that I can place an order later for a collection of meals.
### Scenario 1
| Step | Step Details                                                                                            | Expected Results                                                                    | Actual Results                                                                      | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                                        | Site opened to homepage                                                             | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                                         | Land on the buyer dashboard                                                         | PASS      |
| 3    | Navigate to the Search page at http://localhost:8080/search.                                            | All meal listings are displayed (that fit on the page)                              | The search page displays all the meal listings                                      | PASS      |
| 4    | Select a meal that is out of stock and click Order Now                                                  | Sidebar opens up prompting the user to select the quantity and pickup time desired. | Sidebar opens up prompting the user to select the quantity and pickup time desired. | PASS      |
| 5    | Click the Confirm Order button                                                                          | The search page refreshes.                                                          | The search page refreshes.                                                          | PASS      |
| 6    | Navigate to the My Cart page at http://localhost:8080/buyerDashboard/checkout.                          | The order placed is displayed in the page.                                          | The order placed is displayed in the list                                           | PASS      |

### Scenario 2
| Step | Step Details                                                                                            | Expected Results                                                                                            | Actual Results                                                                      | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                                                                | Site opened to homepage                                                             | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                                                                 | Land on the buyer dashboard                                                         | PASS      |
| 3    | Navigate to the Search page at http://localhost:8080/search.                                            | All meal listings are displayed (that fit on the page)                                                      | The search page displays all the meal listings                                      | PASS      |
| 4    | Select a meal that is out of stock and click Order Now                                                  | Sidebar opens up prompting the user to select the quantity and pickup time desired.                         | Sidebar opens up prompting the user to select the quantity and pickup time desired. | PASS      |
| 5    | Click the Confirm Order button                                                                          | There should be an error message displaying under the Quantity, not letting the order be placed in the cart | Error message displays and item is not added to cart.                               | PASS      |

### Scenario 3
| Step | Step Details                                                                                            | Expected Results                                                                                            | Actual Results                                                                      | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                                                                | Site opened to homepage                                                             | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                                                                 | Land on the buyer dashboard                                                         | PASS      |
| 3    | Navigate to the Search page at http://localhost:8080/search.                                            | All meal listings are displayed (that fit on the page)                                                      | The search page displays all the meal listings                                      | PASS      |
| 4    | Select a meal that is in stock and click Order Now                                                      | Sidebar opens up prompting the user to select the quantity and pickup time desired.                         | Sidebar opens up prompting the user to select the quantity and pickup time desired. | PASS      |
| 5    | Increment the quantity to be more than the portions available.                                          | There should be an error message displaying under the Quantity, not letting the order be placed in the cart | Error message displays and item is not added to cart.                               | PASS      |


## User Story: As a buyer, I want to check out all my items from my cart so that I can place an order for multiple foods at once to collect later.
### Scenario 1: Cart Has Items
| Step | Step Details                                                                                            | Expected Results                                                                | Actual Results                                                                  | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|---------------------------------------------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                                    | Site opened to homepage                                                         | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                                     | Land on the buyer dashboard                                                     | PASS      |
| 3    | Navigate to the My Cart page at http://localhost:8080/buyerDashboard/checkout.                          | The Checkout Page opens and has items in the cart                               | The checkout page opens and there are orders in the cart.                       | PASS      |
| 4    | Click the 'Checkout All Items' button.                                                                  | Redirected to the Buyer Dashboard, where a new order is added to Current Orders | Redirected to the Buyer Dashboard, where a new order is added to Current Orders | PASS      |

### Scenario 2: Cart Has No Items
| Step | Step Details                                                                                            | Expected Results                                                                | Actual Results                                                       | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|----------------------------------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                                    | Site opened to homepage                                              | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                                     | Land on the buyer dashboard                                          | PASS      |
| 3    | Navigate to the My Cart page at http://localhost:8080/buyerDashboard/checkout.                          | The Checkout Page opens and has no items in the cart                            | The checkout page opens and there are no orders in the cart.         | PASS      |
| 4    | Click the 'Checkout All Items' button.                                                                  | Redirected to the Buyer Dashboard, with no change to the Current Orders section | Redirected to the Buyer Dashboard, and there are no new orders added | PASS      |


## User Story: As a customer, I want to withdraw an order I have placed so that I can arrange an alternative meal.
### Scenarios 1-2
| Step | Step Details                                                                                            | Expected Results                                      | Actual Results                                               | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|-------------------------------------------------------|--------------------------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                          | Site opened to homepage                                      | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                           | Land on the buyer dashboard                                  | PASS      |
| 3    | Click the Cancel button on any of your current orders                                                   | Popup opens up confirming whether to cancel the order | The popup confirms whether to go ahead with the cancellation | PASS      |
| 4    | Click the Cancel Order button                                                                           | The order disappears from your current orders         | The order disappears from the current orders                 | PASS      |


-----------------------------------------------------------------------------------------------------------------------------


## User Story: As a cook, I want to be able to view order history so that I can analyze what meals are being ordered the most.
| Step | Step Details                                                                                            | Expected Results                              | Actual Results                           | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|-----------------------------------------------|------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                  | Site opened to homepage                  | PASS      |
| 2    | Sign in to Maria's account (username: cook@test.com, password: password) at http://localhost:8080/login | User should land on the cook's dashboard page | Site landed on cook dashboard            | PASS      |
| 3    | Click the 'Order History' tab to view the previous orders.                                              | User should see the previous orders.          | Order history is displayed and viewable. | PASS      |

## User Story: As a cook I want to accept or reject an order so that I can confirm an order and have an up-to-date record of how many serves of food I have left.
| Step | Step Details                                                                                            | Expected Results                                                                 | Actual Results                                              | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------|-------------------------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                                     | Site opened to homepage                                     | PASS      |
| 2    | Sign in to Maria's account (username: cook@test.com, password: password) at http://localhost:8080/login | User should land on the cook's dashboard page                                    | Site opened on the cook's dashboard page                    | PASS      |
| 3    | Navigate to a new order                                                                                 | User should see current/new orders                                               | User can see current and new orders                         | PASS      |
| 4    | Click 'Cancel' to reject an order                                                                       | A pop up to confirm order cancellation should appear                             | Pop up is visible                                           | PASS      |
| 5    | Click 'Confirm Cancel' to finalise order rejection                                                      | Order should disappear from 'Current Orders' tab and move to 'Order History' tab | Order is moved to Order History and labelled as "Cancelled" | PASS      |