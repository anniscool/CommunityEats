# 0004 — Frontend Rendering Approach

**Date:** 2026-08-12
**Status:** Accepted

## Context
[What problem or question triggered this decision?]
- The suggested frontend rendering approach is Thymeleaf. However, the developing team has much more experience developing with React in comparison to Thymeleaf.
- However, it may disadvantage the team to use React (eg: within other SEPT assessments).

## Options Considered
- Option A: React
- Option B: Thymeleaf

## Decision
[What did you choose?]
Thymeleaf

## Rationale
[Why? What made this option better for your context?]
- The required web framework to be used in the project is Spring Boot, and thus Thymeleaf will be easier to use as it is able to directly integrate into the project. In comparison, using React would require extra integration.
- Thymeleaf is generally considered easier to learn compared to React. Although the developing team are more familiar with React, it may require less time investment to learn Thymeleaf.

## Consequences
[What does this make easier or harder going forward?]
- All individuals in developing are familiar with using React. Therefore, there will be a learning curve with using Thymeleaf, in comparsion to React.
- It will be easier to integrate Thymeleaf into the project as compared to integrating React.