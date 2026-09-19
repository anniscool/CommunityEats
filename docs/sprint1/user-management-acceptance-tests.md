# Acceptance Tests for User Management Epic
The structure of this file is: there is 1 table per user story, with the user story being the title just above the table. All acceptance tests covered under the user management epic can be found below.


## [User: Sign Up]
# As a new user, I want to sign up with my email, so that I can create an account.
| Step | Step Details                                         | Expected Results                                                                     | Actual Results | Pass/Fail |
|------|------------------------------------------------------|--------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                  | Site should open                                                                     | As expected    | Pass      |
| 2    | Click "Sign up" tab from navbar                      | Page should open                                                                     | As expected    | Pass      |
| 3    | Enter all required details                           | Expected that users enter valid inputs.                                              | As expected    | Pass      |
| 4    | Select checkbox to agree to terms and privacy policy | Expected that users select checkbox                                                  | As expected    | Pass      |
| 5    | Click "Create my account"                            | Users should be redirected to login page                                             | As expected    | Pass      |
| 6    | Login with the email and password made during signup | Should be redirected to cook dashboard or buyer dashboard depending on role selected | As expected    | Pass      |

## [Cook: Edit Profile]
# As a cook, I want to edit my profile, so that prospective buyers can get to know me and my food.
| Step | Step Details                                                                 | Expected Results                                  | Actual Results | Pass/Fail |
|------|------------------------------------------------------------------------------|---------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080/cookProfile                                              | Site should open                                  | As expected    | Pass      |
| 2    | Edit the bio to "Passionate home cook who specialises in Vietnamese cuisine" | Expected that users enter valid inputs            | As expected    | Pass      |
| 3    | Click "Save changes"                                                         | Changes are now updated and saved within database | As expected    | Pass      |
                                                                      

## [user story here]
| Step  | Step Details | Expected Results | Actual Results | Pass/Fail |
|-------|--------------|------------------|----------------|-----------|
| 1     |              |                  |                |           |
| 2     |              |                  |                |           |
| 3     |              |                  |                |           |
| 4     |              |                  |                |           |
| 5     |              |                  |                |           |
| 6     |              |                  |                |           |

## [user story here]
| Step  | Step Details | Expected Results | Actual Results | Pass/Fail |
|-------|--------------|------------------|----------------|-----------|
| 1     |              |                  |                |           |
| 2     |              |                  |                |           |
| 3     |              |                  |                |           |
| 4     |              |                  |                |           |
| 5     |              |                  |                |           |
| 6     |              |                  |                |           |

## [user story here]
| Step  | Step Details | Expected Results | Actual Results | Pass/Fail |
|-------|--------------|------------------|----------------|-----------|
| 1     |              |                  |                |           |
| 2     |              |                  |                |           |
| 3     |              |                  |                |           |
| 4     |              |                  |                |           |
| 5     |              |                  |                |           |
| 6     |              |                  |                |           |

## [user story here]
| Step  | Step Details | Expected Results | Actual Results | Pass/Fail |
|-------|--------------|------------------|----------------|-----------|
| 1     |              |                  |                |           |
| 2     |              |                  |                |           |
| 3     |              |                  |                |           |
| 4     |              |                  |                |           |
| 5     |              |                  |                |           |
| 6     |              |                  |                |           |