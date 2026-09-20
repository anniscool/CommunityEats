# Acceptance Tests for Order Pickup Epic
The structure of this file is: there is 1 table per user story, with the user story being the title just above the table. All acceptance tests covered under the order pickup epic can be found below.


## As a buyer, I want to be able to view my order history so that I can revisit previous orders that I have made.
### Scenario 1
| Step  | Step Details                                                                                            | Expected Results                         | Actual Results                    | Pass/Fail |
|-------|---------------------------------------------------------------------------------------------------------|------------------------------------------|-----------------------------------|-----------|
| 1     | Navigate to http://localhost:8080                                                                       | Site should open on homepage             | Site opened to homepage           | PASS      |
| 2     | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard              | Land on the buyer dashboard       | PASS      |
| 3     | Click the Order History tab                                                                             | View a message saying no previous orders | Message saying no previous orders | PASS      |

### Scenario 2
| Step  | Step Details                                                                                            | Expected Results                        | Actual Results                          | Pass/Fail |
|-------|---------------------------------------------------------------------------------------------------------|-----------------------------------------|-----------------------------------------|-----------|
| 1     | Navigate to http://localhost:8080                                                                       | Site should open on homepage            | Site opened to homepage                 | PASS      |
| 2     | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard             | Land on the buyer dashboard             | PASS      |
| 3     | Click the Order History tab                                                                             | View a list of all your previous orders | View a list of all your previous orders | PASS      |

## As a buyer, I want to place an order for my desired food, from a particular food joint so that I can pick up my food at a later time, which may be specified.
| Step  | Step Details                                                                                            | Expected Results                                                                | Actual Results                                                    | Pass/Fail |
|-------|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|-------------------------------------------------------------------|-----------|
| 1     | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                                    | Site opened to homepage                                           | PASS      |
| 2     | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                                     | Land on the buyer dashboard                                       | PASS      |
| 3     | Navigate to http://localhost:8080/search and select a meal                                              | A modal should appear with more meal details                                    | A modal opens with more meal details                              | PASS      |
| 4     | Click order now                                                                                         | A Checkout Order sidebar should open up                                         | Checkout Order sidebar opens up                                   | PASS      |
| 5     | Click on Confirm Order                                                                                  | Redirected to the Buyer Dashboard, where a new order is added to Current Orders | Redirected to Buyer Dashboard, new Order appears in Current Ordes | PASS      |

## As a buyer, I want to view the status of my orders so that I can collect my meal later or arrange alternatives.
| Step  | Step Details                                                                                            | Expected Results                                                      | Actual Results                                   | Pass/Fail |
|-------|---------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------|--------------------------------------------------|-----------|
| 1     | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                          | Site opened to homepage                          | PASS      |
| 2     | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                           | Land on the buyer dashboard                      | PASS      |
| 3     | Make sure you are on the Current Orders tab                                                             | See the status of your current orders in the tag next to the order ID | See order status in the tag next to the Order ID | PASS      |

## As a customer, I want to withdraw an order I have placed so that I can arrange an alternative meal.
| Step  | Step Details                                                                                            | Expected Results             | Actual Results                           | Pass/Fail |
|-------|---------------------------------------------------------------------------------------------------------|------------------------------|------------------------------------------|-----------|
| 1     | Navigate to http://localhost:8080                                                                       | Site should open on homepage | Site opened to homepage                  | PASS      |
| 2     | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard  | Land on the buyer dashboard              | PASS      |
| 3     | Click the Cancel button on any of your current orders                                                   | Order should disappear       | Order disappears from Current Orders tab | PASS      |

### As a cook, I want to be able to view order history so that I can analyze what meals are being ordered the most.
| Step  | Step Details                                                                                            | Expected Results                              | Actual Results                           | Pass/Fail |
|-------|---------------------------------------------------------------------------------------------------------|-----------------------------------------------|------------------------------------------|-----------|
| 1     | Navigate to http://localhost:8080                                                                       | Site should open on homepage                  | Site opened to homepage                  | PASS      |
| 2     | Sign in to Maria's account (username: cook@test.com, password: password) at http://localhost:8080/login | User should land on the cook's dashboard page | Site landed on a whitepage error page    | FAIL      |
| 3     | Click the 'Order History' tab to view the previous orders.                                              | User should see the previous orders.          | Order history is displayed and viewable. | PASS      |

### As a cook I want to accept or reject an order so that I can confirm an order and have an up-to-date record of how many serves of food I have left.
| Step  | Step Details                                                                                            | Expected Results                                                                 | Actual Results | Pass/Fail |
|-------|---------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------|----------------|-----------|
| 1     | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                                     |                |           |
| 2     | Sign in to Maria's account (username: cook@test.com, password: password) at http://localhost:8080/login | User should land on the cook's dashboard page                                    |                |           |
| 3     | Navigate to a new order                                                                                 | User should see current/new orders                                               |                |           |
| 4     | Click 'Cancel' to reject an order                                                                       | A pop up to confirm order cancellation should appear                             |                |           |
| 5     | Click 'Confirm Cancel' to finalise order rejection                                                      | Order should disappear from 'Current Orders' tab and move to 'Order History' tab |                |           |