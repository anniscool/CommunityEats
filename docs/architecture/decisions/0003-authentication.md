# 0003 — Authentication

**Date:** 2026-08-13
**Status:** Accepted

## Context
[What problem or question triggered this decision?]
- The software needs an authentication system that allows users to securely register, login, and access features that are only available with an account.
- The solution should be reasonably easy to implement whilst being secure to allocate more time on the system's features.

## Options Considered
- Option A: Spring Boot Security + Server-side Sessions + Argon2id
- Option B: Spring Boot Security + Server-side Sessions + bcrypt
- Option C: Spring Boot Security + JSON Web Token (JWT)
- Option D: Spring Boot Security + OAuth 2.0 + OpenID Connect

## Decision
[What did you choose?]
- Option A: Spring Boot Security + Server-side Sessions + Argon2id

## Rationale
[Why? What made this option better for your context?]
- Spring Boot Security provides built-in authentication, authorization, password encoding, and session management.
- Argon2id is familiar to the development team, which eliminates a learning curve.
- JWT and OAuth 2.0/OIDC would introduce additional complexity that is not required for the application's current requirements.

## Consequences
[What does this make easier or harder going forward?]
- Spring Boot Security provides built-in authentication, reducing the amount of custom security code required.
- Password security is handled through Argon2id hashing rather than requiring the team to develop its own password-hashing solution.
- The application will need to manage server-side sessions, including session expiry, logout, and secure session configuration.
- Adding social login or supporting separate applications in the future may require changing or extending the current authentication architecture.