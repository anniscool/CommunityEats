# System Architecture
![Architecture Diagram of CommunityEats application](../images/SEPT_architecture_diagram.png)

# Component Descriptions
- Frontend
  - includes the ui of the application
  - it is how the user interacts with the system
  - requests from user interaction are generated in the frontend and communicated to the controller
  - ADR decision is to use thymeleaf for the frontend of our project

- Controller
  - controller receives and handles requests made by user through the user interface
  - it sends the required query to the service layer

- Service
  - completes the calculations based on the request sent from the controller
  - uses the data that the repository retrieves to complete calculations

- Repositories
  - retrieves the requested data from the database 
  - sends the retrieved data to the service component for required calculations to be made

- Database
  - stores the data of the application