## [Admin: View User Listings]
# As an admin, I want to view all cook listings, so that I can determine if listings are appropriate. (AC1)
| Step | Step Details                                                                                                                   | Expected Results           | Actual Results | Pass/Fail |
|------|--------------------------------------------------------------------------------------------------------------------------------|----------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                            | Site opens                 | As expected    | Pass      |
| 2    | On signup page (localhost:8080/login) enter credentials: username = "admin@test.com", password = "password" and click "Log in" | Credentials work           | As expected    | Pass      |
| 3    | Click "Meal Listings" tab                                                                                                      | Tab opens                  | As expected    | Pass      |
| 4    | View all (seeded) meal listings.                                                                                               | Meal listings are visible. | As expected    | Pass      |

## [Admin: View User Listings]
# As an admin, I want to view all cook listings, so that I can determine if listings are appropriate. (AC2)
| Step | Step Details                                                                                                                   | Expected Results                                    | Actual Results | Pass/Fail |
|------|--------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                            | Site opens                                          | As expected    | Pass      |
| 2    | On signup page (localhost:8080/login) enter credentials: username = "admin@test.com", password = "password" and click "Log in" | Credentials work                                    | As expected    | Pass      |
| 3    | On "Platform Users" tab, click "Deactivate User" for all the platform users.                                                   | Users get deleted                                   | As expected    | Pass      |
| 4    | Click on "Meal Listings" tab                                                                                                   | See a 'No meal listings have been made yet' message | As expected    | Pass      |

## [Admin: Remove User Listings]
# As an admin, I want to remove inappropriate listings, so that the CommunityEats platform contains only relevant listings. (AC1)
| Step | Step Details                                                                                                                   | Expected Results                                                                                                                                                   | Actual Results | Pass/Fail |
|------|--------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                            | Site opens                                                                                                                                                         | As expected    | Pass      |
| 2    | On signup page (localhost:8080/login) enter credentials: username = "admin@test.com", password = "password" and click "Log in" | Credentials work                                                                                                                                                   | As expected    | Pass      |
| 3    | Click "Meal Listings" tab                                                                                                      | Tab opens, and all meal listings are visible                                                                                                                       | As expected    | Pass      |
| 4    | Click "Delete Listing" button on the "Chicken Adobo" meal listing and confirm "Ok" in popup                                    | Meal listing has been deleted, and user is redirected back to "Platform Users" tab. "Maria Santos" now has 1 strike. (Chicken Adobo meal listing belonged to her). | As expected    | Pass      |

## [Admin: Add Strikes to User Account]
# As an admin, I want to add a strike onto a cook/buyer's account, so that users are encouraged to act appropriately on the CommunityEats platform. (AC1)
| Step | Step Details                                                                                                                  | Expected Results                                             | Actual Results | Pass/Fail |
|------|-------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                           | Site opens                                                   | As expected    | Pass      |
| 2    | On login page (localhost:8080/login) enter credentials: username = "admin@test.com", password = "password" and click "Log in" | Login is successful and user is directed to admin dashboard. | As expected    | Pass      |
| 3    | Click "Add Strike" button for "Maria Santos" user                                                                             | Number of strikes on user card has been updated.             | As expected    | Pass      |

## [Admin: Add Strikes to User Account]
# As an admin, I want to add a strike onto a cook/buyer's account, so that users are encouraged to act appropriately on the CommunityEats platform. (AC2)
| Step | Step Details                                                                                                                  | Expected Results                                                                                                   | Actual Results | Pass/Fail |
|------|-------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                           | Site opens                                                                                                         |                |           |
| 2    | On login page (localhost:8080/login) enter credentials: username = "admin@test.com", password = "password" and click "Log in" | Login is successful and user is directed to admin dashboard.                                                       |                |           |
| 3    | Click "Meal Listings" tab                                                                                                     | All meal listings are visible.                                                                                     |                |           |
| 4    | Click "Delete Listing" button on the "Chicken Adobo" meal listing and confirm "Ok" in popup                                   | Meal listing has been deleted and user is redirected back to "Platform Users" tab and "Maria Santos" has 1 strike. |                |           |

## [Admin: Add Strikes to User Account]
# As an admin, I want to add a strike onto a cook/buyer's account, so that users are encouraged to act appropriately on the CommunityEats platform. (AC3)
| Step | Step Details                                                                                                                  | Expected Results                                             | Actual Results | Pass/Fail |
|------|-------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                           | Site opens                                                   | As expected    | Pass      |
| 2    | On login page (localhost:8080/login) enter credentials: username = "admin@test.com", password = "password" and click "Log in" | Login is successful and user is directed to admin dashboard. | As expected    | Pass      |
| 3    | Click "Add Strike" twice for "Maria Santos".                                                                                  | Number of strikes for "Maria Santos" is 2.                   | As expected    | Pass      |
| 4    | Click "Add Strike" one more time for "Maria Santos".                                                                          | "Maria Santos" user has been deleted from the database.      | As expected    | Pass      |

## [Admin: View User]
# As an admin, I want to be able to view all users on the platform, so that I am able to manage the users of the platform. (AC1)
| Step | Step Details                                                                                                                  | Expected Results                                             | Actual Results | Pass/Fail |
|------|-------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                           | Site opens                                                   | As expected    | Pass      |
| 2    | On login page (localhost:8080/login) enter credentials: username = "admin@test.com", password = "password" and click "Log in" | Login is successful and user is directed to admin dashboard. | As expected    | Pass      |
| 3    | View all users on the pplatform                                                                                               | All users on the platform as visible.                        | As expected    | Pass      |

## [Admin: View User]
# As an admin, I want to be able to view all users on the platform, so that I am able to manage the users of the platform. (AC2)
| Step | Step Details                                                                                                                  | Expected Results                                                | Actual Results | Pass/Fail |
|------|-------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                           | Site opens                                                      | As expected    | Pass      |
| 2    | On login page (localhost:8080/login) enter credentials: username = "admin@test.com", password = "password" and click "Log in" | Login is successful and user is directed to admin dashboard.    | As expected    | Pass      |
| 3    | Click "Deactivate User" on all user cards.                                                                                    | All users cards are removed an page displays "No current users" | As expected    | Pass      |

## [Admin: Deactivate Users]
# As an admin, I want to deactivate users, so that only users who use CommunityEats for its intended purpose have an account. (AC1)
| Step | Step Details                                                                                                                  | Expected Results                                                     | Actual Results | Pass/Fail |
|------|-------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                           | Site opens                                                           | As expected    | Pass      |
| 2    | On login page (localhost:8080/login) enter credentials: username = "admin@test.com", password = "password" and click "Log in" | Login is successful and user is directed to admin dashboard.         | As expected    | Pass      |
| 3    | Click "Deactivate User" on "Maria Santos" user card.                                                                          | "Maria Santos" user card is no longer visible among other user cards | As expected    | Pass      |
| 4    | Logout                                                                                                                        | User is logged out and redirected to login page.                     | As expected    | Pass      |
| 5    | Try to login as "Maria Santos" (username = "cook@test.com", password = "password")                                            | User "Maria Santos" is not able to log into their account anymore.   | As expected    | Pass      |