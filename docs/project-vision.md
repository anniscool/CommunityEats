# Project Vision — CommunityEats
## Project Option
CommunityEats

## Problem Statement
Many local communities have limited takeaway options, with most choices consisting of fast food or packaged meals, making it difficult for residents to enjoy authentic and culturally diverse cuisine without travelling outside their suburb. While online food delivery platforms offer greater variety, additional service and delivery fees make these meals more expensive, even for customers who are willing to pick up their own orders. At the same time, many talented home cooks are unable to share their food with the wider community due to the high costs and financial risks of opening a restaurant. As a result, communities miss out on diverse, home-cooked meals, and local cooks lose opportunities to showcase their culinary skills and earn an income. CommunityEats aims to bridge this gap by connecting home cooks with nearby food lovers through a pickup-based platform, making authentic local cuisine more accessible while reducing costs for customers and lowering the barriers for aspiring food entrepreneurs.

## User Roles
| Role           | Description                                                                                                                                                                          |
|----------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| New Cook       | A new user who is registering as a cook. They would typically wish to start a business on a small scale or pursue their cooking passion by selling food from their homes.            |
| Returning Cook | Cooks who have already started selling food. Potentially established small businesses wanting to expand their reach.                                                                 |
| Cook           | This user cooks the food and sells the food to the customers (Buyers). They handle their menus, pickup locations, communication, etc.                                                |
| Buyer          | Local community members looking to get food from local areas and probably have a desire to support local business. They place orders and can explore the menus of Cooks around them. |
| Admin          | Official moderator who can remove inappropriate listings and monitor accounts.                                                                                                       |

## Core Features
[Bullet list of the main feature areas — name and one-liner each]
- Registration - Members in the local community can choose to register as home cooks or as customers who want to find home cooked meals available close to their home
- Meals - Cooks can list their meals with complete meals details and cook details. This allows customers to understand the exact ingredients that are in meals and since the meals are home cooked they are much cleaner then the fast food available on other food delivery apps
- Pick Up - Once a customer places their order they can go to pick up their meal which means that they can pickup their food at their convenience and eliminates the delivery and service costs of typical food delivery apps that are available in the current market
- Reviews - Customers are able to view top reviews and star rating of the cooks when they view their profile and they are able to leave reviews after they have placed and received their order
- Admin Tools - Admins of the platform are able to view all users and manage their access rights on the platform. They will monitor for any inappropriate activities and will have the authorities to remove users from the platform if they deem necessary.

## Non-Functional Requirements
- Security: All users should be authenticated before accessing the system.
- Performance: After a buyer places an order from a cook, the system should alert the cook via the user interface within 5 seconds.
- Usability: Cooks should be able to accept buyer orders with a maximum of 2 interactions with the system.
- Usability: Buyers should be able to complete core tasks (such as searching for meal listings, placing an order, and pickup) after 5 minutes of training.
- Accuracy: After buyers input specific search and filter parameters, the system should display the correct meal listings that accurately reflect the inputted parameters.

## Assumptions and Constraints
[What have you assumed? What are you not building? What are the technical constraints?]
- An online transaction system will not be built, and all payments will take place in cash in person, at order pickup.
- It is assumed that there is no delivery option, and that all orders are pickup only.
- A technical constraint is that the system will need to be built with Java and Spring Boot. 
- It is assumed that 'local' means the time taken to reach the cook's house from the buyer's house should not exceed 10 minutes

## Dependencies
[External libraries, APIs, or services beyond the mandatory tech stack]
### MAIN
* ThymeLeaf (Front-end)
* spring-boot-starter-web (Api includes Tomcat)
* spring-boot-starter-security (User Authentication)
* spring-boot-starter-data-jpa (JPA - MySQL database connector that maps database rows to java objects)
* Lombok (Removes boilerplate code)
* spring-boot-starter-webflux (Webclient for external API calls)

#### Address Validation
* Addresses API (AusPost)

#### Testing
1. spring-boot-starter-test (incl. JUnit Jupiter, Hamcrest and Mockito)

### Extension (Subject to change)
#### Geolocation
1. Google Maps
2. Open Street Map

#### Notification and Messaging
1. spring-boot-starter-websocket

## Change Log
| Date | Change                      | Author   | 
|------|-----------------------------|----------| 
| 3/8  | Initial Setup               | Hannah   |
| 7/8  | Adding vision details       | All      |
| 17/8 | Adding dependencies details | Annabell |