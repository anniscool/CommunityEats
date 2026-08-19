# 0002 — Database

**Date:** 2026-08-13
**Status:** Accepted

## Context
[What problem or question triggered this decision?]
- The suggested database to use is MySQL in this course. This is also something that everyone in the team is familiar with.
- However, our Product Owner (Dale) mentioned that PostgreSQL is very good. But, no one in the group is familiar with this.

## Options Considered
- Option A: MySQL
    + good for small numbers of users
    + better when updates are infrequent and rare
      + better for reads than writes
    + smaller learning curve
    + simple to set up
- Option B: PostgreSQL
    + "more flexibility in data types, scalability, concurrency and data integrity"
    + supports ACID principles
    + supports storing data as objects - helps when programming in Java
    + better for complex queries
    + steep learning curve & complex setup
    + much better when there are frequent writes

## Decision
[What did you choose?]
MySQL

## Rationale
[Why? What made this option better for your context?]
- This is what is recommended in the assignment as the base database to use
- The fact that all group members are familiar with how to use MySQL, in particular, with Java will reduce the learning curve and thus save time that could be dedicated to completing other tasks

## Consequences
[What does this make easier or harder going forward?]
- This will make it harder to perform more complex queries which may affect the performance of the application due to the frequent updates that will be made as the number of users using the application grow
- Again, it may affect performance as a project such as this would have to support a large number of users
- It also may cause some inconvenience when storing data as advanced data structures such as arrays and objects are not as well-supported by MySQL

## References
Source: https://aws.amazon.com/compare/the-difference-between-mysql-vs-postgresql/
Accessed 13/08/2026