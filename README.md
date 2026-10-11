# RMIT COSC2299 SEPT Major Project

# Group Information
Group-P06-07

## Members
* Hannah Pham (s4164624)
* Ananya Venkatesh Babu (s4164413)
* Annabell Jong (s4169487)
* Bhargavi Patil (s4167033)
* Shravani Bhosale (s4171592)
* Fevie Mariam Llave (s4168573)

## Run Using
```bash
mvn clean spring-boot:run     # run the application locally

docker-compose build          # to build the docker images
docker-compose up             # starts the website and adminer
```
You can access Adminer to see the MySQL Database at: http://localhost:9000
```bash
System: MySQL / MariaDB
Server: mysql-db
Username: root
Password: rootpass            # (or as set by MYSQL_ROOT_PASSWORD in docker-compose.yml) NOTE: this is a development-only credential for local use.
Database: community_eats
```

## Testing the Workflow
To test the workflow, please run act in the terminal
```bash
act
```

## Guidance
Please find the Official User Guide [here](docs/sprint2/user-guide.md) for a summary of how to use the application.

## Records
* GitHub Repository: https://github.com/rmit-cosc2299/sept-2026-group-project-hannahhpham 
* GitHub Project Board: https://github.com/orgs/rmit-cosc2299/projects/105
* Notion Board (for calendar, misc links, notes, and things that aren't able to be done on Project Board): https://app.notion.com/p/SEPT-Group-Project-P06-07-3ad281c6814b80bca646e8ffc4e78f31?source=copy_link

## AWS ECR
- s4169487@student.rmit.edu.au

## Java version
- 17.0.2

## CI/CD and Containerisation 
- Evidence that Github Actions CI runs successfully (please note that due to credits running out, we are unable to provide a more current screenshot)
![Github Actions](docs/images/github-actions.png)
- On Act, this outputs
![Act Output](docs/images/ci-workflow-through-act.png)
- Clean 'docker-compose up'
![Terminal Output](docs/images/docker-compose-up.png)
![Docker Desktop](docs/images/docker-desktop.png)

## Use of AI
- Figma Make was used to generate designs for the user interface. Note that although Figma Make created the design, the actual user interface was coded by hand.
- ChatGPT was used to generate dummy data and the SQL insert statements (which can be found in src/main/resources/database/insert.sql)

See [Instructions](INSTRUCTIONS.md)
