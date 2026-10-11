# Acceptance Tests for Reviews and Ratings Epic
The structure of this file is: there is 1 table per user story, with the user story being the title just above the table. All acceptance tests covered under the order pickup epic can be found below.

## User Story: As a buyer, I want to delete my review of a cook so thatI can retract my prior review as I no longer want my review displayed on the cook’s profile.
#### Please note: This has been merged into the update review user story
### Scenario 1: Delete Review
Note: I am assuming that you have a review that has been posted within the past week.

| Step | Step Details                                                                                            | Expected Results                                              | Actual Results                                | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------|-----------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                  | Site opened to homepage                       | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                   | Land on the buyer dashboard                   | PASS      |
| 3    | Select the 'My Reviews' tab.                                                                            | Shows all the reviews posted by the buyer                     | All reviews posted by the buyer are displayed | PASS      |
| 4    | Find your desired review to delete and click the 'Delete Review' button.                                | Popup displaying confirmation shows                           | Popup displays confirmation message           | PASS      |
| 5    | Click the 'Delete Review' button in the popup.                                                          | The Buyer Dashboard switches back to the 'Current Orders' tab | Switches back to the 'Current Orders' tab     | PASS      |
| 6    | Switch back to the 'My Reviews' tab and find the review you deleted.                                    | The text should be cleared                                    | Text is cleared                               | PASS      |

### Scenario 2: Cancel
| Step | Step Details                                                                                            | Expected Results                          | Actual Results                                | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|-------------------------------------------|-----------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage              | Site opened to homepage                       | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard               | Land on the buyer dashboard                   | PASS      |
| 3    | Select the 'My Reviews' tab.                                                                            | Shows all the reviews posted by the buyer | All reviews posted by the buyer are displayed | PASS      |
| 4    | Find your desired review to delete and click the 'Delete Review' button.                                | Popup displaying confirmation shows       | Popup displays confirmation message           | PASS      |
| 5    | Click the 'Cancel' button in the popup.                                                                 | The popup closes and the review remains   | Popup closes and the review remains unchanged | PASS      |

### Scenario 3: Review older than 1 week old
Note: I am assuming that you have a review that is older than 1 week old.

| Step | Step Details                                                                                            | Expected Results                                              | Actual Results                                | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------|-----------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                  | Site opened to homepage                       | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                   | Land on the buyer dashboard                   | PASS      |
| 3    | Select the 'My Reviews' tab.                                                                            | Shows all the reviews posted by the buyer                     | All reviews posted by the buyer are displayed | PASS      |
| 4    | Find your desired review to delete and click the 'Delete Review' button.                                | Popup displaying confirmation shows                           | Popup displays confirmation message           | PASS      |
| 5    | Click the 'Delete Review' button in the popup.                                                          | The Buyer Dashboard switches back to the 'Current Orders' tab | Switches back to the 'Current Orders' tab     | PASS      |
| 6    | Switch back to the 'My Reviews' tab and find the review you deleted.                                    | The review should remain unchanged.                           | Entire review remains unchanged               | PASS      |


## User Story: As a buyer, I want to delete my rating of a cook so that I can retract my prior rating as I no longer want my rating displayed on the cook’s profile.
### Scenario 1: Delete Review
Note: I am assuming that you have a review that has been posted within the past week.

| Step | Step Details                                                                                            | Expected Results                                 | Actual Results                                  | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|--------------------------------------------------|-------------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                     | Site opened to homepage                         | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                      | Land on the buyer dashboard                     | PASS      |
| 3    | Select the 'My Reviews' tab.                                                                            | Shows all the reviews posted by the buyer        | All reviews posted by the buyer are displayed   | PASS      |
| 4    | Find your desired review to delete and click the 'Delete Rating' button.                                | Popup displaying confirmation shows              | Popup displays confirmation message             | PASS      |
| 5    | Click the 'Delete Rating' button in the popup.                                                          | The review disappears from the 'My Reviews' tab. | The review disappears from the 'My Reviews' tab | PASS      |

### Scenario 2: Cancel
| Step | Step Details                                                                                            | Expected Results                                                           | Actual Results                                                           | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------|--------------------------------------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                               | Site opened to homepage                                                  | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                                | Land on the buyer dashboard                                              | PASS      |
| 3    | Select the 'My Reviews' tab.                                                                            | Shows all the reviews posted by the buyer                                  | All reviews posted by the buyer are displayed                            | PASS      |
| 4    | Find your desired review to delete and click the 'Delete Rating' button.                                | Popup displaying confirmation shows                                        | Popup displays confirmation message                                      | PASS      |
| 5    | Click the 'Cancel' button in the popup.                                                                 | The popup closes and the review remains unchanged in the 'My Reviews' tab. | Popup is closed and the review remains unchanged in the 'My Reviews' tab | PASS      |

### Scenario 3: Review older than 1 week old
Note: I am assuming that you have a review that is older than 1 week old.

| Step | Step Details                                                                                            | Expected Results                                              | Actual Results                                | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------|-----------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                  | Site opened to homepage                       | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                   | Land on the buyer dashboard                   | PASS      |
| 3    | Select the 'My Reviews' tab.                                                                            | Shows all the reviews posted by the buyer                     | All reviews posted by the buyer are displayed | PASS      |
| 4    | Find your desired review to delete and click the 'Delete Rating' button.                                | Popup displaying confirmation shows                           | Popup displays confirmation message           | PASS      |
| 5    | Click the 'Delete Rating' button in the popup.                                                          | The Buyer Dashboard switches back to the 'Current Orders' tab | Switches back to the 'Current Orders' tab     | PASS      |
| 6    | Switch back to the 'My Reviews' tab and find the review you deleted.                                    | The review should remain unchanged.                           | Entire review remains unchanged               | PASS      |

## User Story: As a prospective buyer, I want to view the ratings and reviews of cooks so that I can see other people's experience of a cook I order and I can determine the cook that I want to order from
| Step | Step Details                               | Expected Results                                                       | Actual Results | Pass/Fail |
|------|--------------------------------------------|------------------------------------------------------------------------|----------------|-----------|
| 1    | Navigate to http://localhost:8080/search   | The searchpage of CommunityEats appears, with meal listing cards       | As expected    | Pass      |
| 2    | Click on a meal listing                    | The meal listing modal should appear                                   | As expected    | Pass      |
| 3    | Click on the reviews tab of the modal      | Reviews and ratings for the meal listing should appear                 | As expected    | Pass      |
| 4    | Click on the Cook Details tab of the modal | Details about the cook, including their average rating, should appear  | As expected    | Pass      |
| 5    | Click on the 'view full cook profile' link | Should redirect user to the cook's profile view page                   | As expected    | Pass      |
| 6    | Click on the 'reviews' button              | Reviews and ratings related to that cook's meal listings should appear | As expected    | Pass      |

## User Story: As a buyer, I want to edit or adjust my rating of a cook, so that I can amend any mistakes on my prior rating.
### Scenario 1: Amend Rating

| Step | Step Details                                                                                            | Expected Results                                              | Actual Results                                | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------|-----------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                  | Site opened to homepage                       | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                   | Land on the buyer dashboard                   | PASS      |
| 3    | Select the 'My Reviews' tab.                                                                            | Shows all the reviews posted by the buyer                     | All reviews posted by the buyer are displayed | PASS      |
| 4    | Find your desired review to update and click the 'Review' button.                                       | Popup displaying confirmation shows                           | Popup displays confirmation message           | PASS      |
| 5    | Change the stars on the modal                                                                           | The stars change                                              | Switches back to the 'Current Orders' tab     | PASS      |
| 6    | Click submit review                                                                                     | The Buyer Dashboard switches back to the 'Current Orders' tab | Switches back to the 'Current Orders' tab     | PASS      |

### Scenario 2: Invalid input
| Step | Step Details                                                                                            | Expected Results                                              | Actual Results                                | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------|-----------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                  | Site opened to homepage                       | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                   | Land on the buyer dashboard                   | PASS      |
| 3    | Select the 'My Reviews' tab.                                                                            | Shows all the reviews posted by the buyer                     | All reviews posted by the buyer are displayed | PASS      |
| 4    | Find your desired review to update and click the 'Review' button.                                       | Popup displaying confirmation shows                           | Popup displays confirmation message           | PASS      |
| 5    | Don't change the stars                                                                                  | The stars change                                              | Switches back to the 'Current Orders' tab     | PASS      |
| 6    | Click submit review                                                                                     | The Buyer Dashboard switches back to the 'Current Orders' tab | Switches back to the 'Current Orders' tab     | PASS      |

## User Story: As a buyer, I want to edit or adjust my review of a cook, so that I can amend any mistakes on my prior review.
### Scenario 1: Amend Review

| Step | Step Details                                                                                            | Expected Results                                              | Actual Results                                | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------|-----------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                  | Site opened to homepage                       | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                   | Land on the buyer dashboard                   | PASS      |
| 3    | Select the 'My Reviews' tab.                                                                            | Shows all the reviews posted by the buyer                     | All reviews posted by the buyer are displayed | PASS      |
| 4    | Find your desired review to delete and click the 'Review' button.                                       | Popup displaying confirmation shows                           | Popup displays confirmation message           | PASS      |
| 5    | Type in your review                                                                                     | The review is changed                                         | Input is changed                              | PASS      |
| 6    | Click submit review                                                                                     | The Buyer Dashboard switches back to the 'Current Orders' tab | Switches back to the 'Current Orders' tab     | PASS      |

### Scenario 2: Invalid input
| Step | Step Details                                                                                            | Expected Results                                              | Actual Results                                | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------|-----------------------------------------------|-----------|
| 1    | Navigate to http://localhost:8080                                                                       | Site should open on homepage                                  | Site opened to homepage                       | PASS      |
| 2    | Sign in to Jack's account (username: buyer@test.com, password: password) at http://localhost:8080/login | Land on the buyer dashboard                                   | Land on the buyer dashboard                   | PASS      |
| 3    | Select the 'My Reviews' tab.                                                                            | Shows all the reviews posted by the buyer                     | All reviews posted by the buyer are displayed | PASS      |
| 4    | Find your desired review to delete and click the 'Review' button.                                       | Popup displaying confirmation shows                           | Popup displays confirmation message           | PASS      |
| 5    | Don't change the review box                                                                             | The prior review persists                                     | The input is persistant                       | PASS      |
| 6    | Click submit review                                                                                     | The Buyer Dashboard switches back to the 'Current Orders' tab | Switches back to the 'Current Orders' tab     | PASS      |
