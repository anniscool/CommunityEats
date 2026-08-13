# 0002 — Deployment

**Date:** 2026-08-12
**Status:** Accepted

## Context
[What problem or question triggered this decision?]
- Some methods to use Docker seem trickier than others. Combined with the team's lack of experience with Docker, we are inclined to use a more simple approach for simplicity.
- However, we are unsure if other approaches are more/less costly (in regards to learning curve, time taken to set up, simplicity) as compared to the above option.

## Options Considered
- Option A: Single container
- Option B: Two containers: app and database
- Option C: Three containers: frontend, backend, and database

## Decision
[What did you choose?]
- Two containers; one for the app (frontend and backend), and one for the database.

## Rationale
[Why? What made this option better for your context?]
- After some research on the internet, we found that it is considered bad practise to run multiple processes in the same Docker container. This means that using multiple containers is preferred over using 1 container.
- Using three containers would be difficult, especially after the 0004-frontend ADR has been finalised (resulting in Thymeleaf being used instead of React). Having frontend and backend in separate containers is less feasible with Thymeleaf and Spring Boot, as Thymeleaf runs inside Spring Boot (and thus, there's no clear separation).
- Therefore, we've decided to use two containers.

## Consequences
[What does this make easier or harder going forward?]
- It may be more difficult to set up multiple containers due to the team's inexperience.
- However, using multiple containers means that the app and database will be separated; thus, it will be easier to ascertain where any possible errors are coming from due to modularity.