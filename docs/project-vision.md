# Project Vision — [Project Name]
## Project Option
CommunityEats

## Problem Statement
[One paragraph: what problem does this solve, and for whom?]


## User Roles
| Role  | Description |
|-------|-------------|
| Cook  | This user   |
| Buyer | ...         |
| Admin | ...         |

## Core Features
[Bullet list of the main feature areas — name and one-liner each]

## Non-Functional Requirements
- Security: All users should be authenticated before accessing the system.
- Performance: After a buyer places an order from a cook, the system should alert the cook via the user interface within 5 seconds.
- Usability: Cooks should be able to accept buyer orders with a maximum of 2 interactions with the system.
- Usability: Buyers should be able to complete core tasks (such as searching for meal listings, placing an order, and pickup) after 5 minutes of training.
- Performance/Accuracy: The locations of meal listings on the map interface should be within 50m of the actual location.

## Assumptions and Constraints
[What have you assumed? What are you not building? What are the technical constraints?]

## Dependencies
[External libraries, APIs, or services beyond the mandatory tech stack]
### MAIN
* ThymeLeaf (Front-end)
* spring-boot-starter-web (Api includes Tomcat)
* spring-boot-starter-security (User Authentication)

#### Payments 
* Stripe (Online transactions)

#### Address Validation
* Addresses API (AusPost)


### Extension (Subject to change)
#### Geolocation
1. Google Maps
2. Open Street Map

#### Notification and Messaging
1. spring-boot-starter-websocket

#### Testing
1. spring-boot-starter-test (incl. JUnit Jupiter, Hamcrest and Mockito)

## Change Log
| Date | Change        | Author | 
|------|---------------|--------| 
| 3/8  | Initial Setup | Hannah |
| ...  | ...           |        |