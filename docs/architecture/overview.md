# System Architecture

[//]: # (![Architecture Diagram of CommunityEats application]&#40;../images/SEPT_architecture_diagram.png&#41;)
![Architecture Diagram of CommunityEats application](../images/sept_architecture_diagram_updated_sprint2.png)

# Component Descriptions
Frontend
* includes the ui of the application
* it is how the user interacts with the system
* requests from user interaction are generated in the frontend and communicated to the controller
* ADR decision is to use thymeleaf for the frontend of our project

Controller
* controller receives and handles requests made by user through the user interface
* it sends the required query to the service layer

Service
* completes the calculations based on the request sent from the controller
* uses the data that the repository retrieves to complete calculations

Repositories
* retrieves the requested data from the database
* sends the retrieved data to the service component for required calculations to be made

Database
* stores the data of the application

User Management (Cook, Buyer, Admin):
* Sign Up: This is where new cooks and new buyers can create an account
* Login: This is where returning cooks and returning buyers login to their accounts
* Cook Profile: This is where the cook can edit their profile.
* Buyer Profile: This is where the buyer can edit their profile.
* Admin Profile: This is where the admin can edit their profile.

Meal listings:
* Create Meal Listing: A cook can create a meal listing from their dashboard that will be visible to buyers.
* Edit Meal Listing: A cook can edit a previously made meal listing and the changes are reflected on the buyer page.
* Delete Meal Listing: A cook and admin can delete a previously made meal listing.
* Filter Meal Listings: A buyer can filter through meal listings that are visible to them.

Orders:
* Order History: Cooks and buyers can view order history and details of previous orders.
* Shopping Cart: Buyers should be able to see the meals that they add to their shopping cart.
* Accept/Reject: The cook is able to accept and reject orders made to them.
* Order Status: Cooks and buyers should be able to view the status of their orders.
* Withdraw Order: Buyer should be able to withdraw an order that they have made if they change their mind.
* Checkout: Buyers are able to enter payment details and place their order.

Admin:
* View Users: Admin is able to view all users on the platform.
* View Meal Listings: Admin is able to view meal listings made by cooks.
* Deactivate User: If deemed required, admin is able to deactivate a user’s account.
* Remove User: If deemed required, admin is able to remove a user.
* Put Strike on User: If deemed required, admin is able to put a strike on a user’s account.

Reviews and ratings:
* Add Review/Rating: Buyer is able to add a review or rating for a cook for an order that they have received.
* Edit Review/Rating: Buyer is able to edit a previously made review or rating.
* Delete Review/Rating: Buyer is able to delete a previously made review or rating.
* View Review/Rating: Cook is able to view reviews and ratings made by different buyers.
* Respond to Review: Cook is able to respond to reviews made by buyers.
