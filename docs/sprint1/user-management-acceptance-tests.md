# Acceptance Tests for User Management Epic
The structure of this file is: there is 1 table per user story, with the user story being the title just above the table. All acceptance tests covered under the user management epic can be found below.


## [User: Sign Up]
# As a new user, I want to sign up with my email, so that I can create an account. (AC1)
| Step | Step Details                                         | Expected Results                                                                     | Actual Results | Pass/Fail |
|------|------------------------------------------------------|--------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                  | Site should open                                                                     | As expected    | Pass      |
| 2    | Click "Sign up" tab from navbar                      | Page should open                                                                     | As expected    | Pass      |
| 3    | Enter all required details                           | Expected that users enter valid inputs.                                              | As expected    | Pass      |
| 4    | Select checkbox to agree to terms and privacy policy | Expected that users select checkbox                                                  | As expected    | Pass      |
| 5    | Click "Create my account"                            | Users should be redirected to login page                                             | As expected    | Pass      |
| 6    | Login with the email and password made during signup | Should be redirected to cook dashboard or buyer dashboard depending on role selected | As expected    | Pass      |

## [Cook: Edit Profile]
# As a cook, I want to edit my profile, so that prospective buyers can get to know me and my food. (AC1)
| Step | Step Details                                                                 | Expected Results                                   | Actual Results | Pass/Fail |
|------|------------------------------------------------------------------------------|----------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080/cookProfile                                              | Site should open                                   | As expected    | Pass      |
| 2    | Edit the bio to "Passionate home cook who specialises in Vietnamese cuisine" | Expected that users enter valid inputs             | As expected    | Pass      |
| 3    | Click "Save changes"                                                         | Changes are now updated and saved within database  | As expected    | Pass      |
| 4    | Reload localhost:8080/cookProfile                                            | Changes have been updated, and are visible on site | As expected    | Pass      |


## [User: Sign Up]
# As a new user, I want to sign up with my email, so that I can create an account. (AC2)
| Step | Step Details                                                              | Expected Results                                                                             | Actual Results | Pass/Fail |
|------|---------------------------------------------------------------------------|----------------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                       | Site should open                                                                             | As expected    | Pass      |
| 2    | Click "Sign up" tab from navbar                                           | Page should open                                                                             | As expected    | Pass      |
| 3    | Sign up with en email that is already in use, rest of inputs remain valid | No errors appears on page yet                                                                | As expected    | Pass      |
| 4    | Click "Create my account"                                                 | An error should appear, "An account with this email already exists". Account is not created. | As expected    | Pass      |
| 5    | Use a new email that is not currently in use                              | No errors appear on page                                                                     | As expected    | Pass      |
| 6    | Click "Create my account"                                                 | Account creation is successful upon use of a new email.                                      | As expected    | Pass      |

## [User: Sign Up]
# As a new user, I want to sign up with my email, so that I can create an account. (AC3)
| Step | Step Details                                                                                 | Expected Results                                                                                        | Actual Results | Pass/Fail |
|------|----------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                          | Site should open                                                                                        | As expected    | Pass      |
| 2    | Click "Sign up" tab from navbar                                                              | Page should open                                                                                        | As expected    | Pass      |
| 3    | Sign up with valid inputs, and for password and confirm password fields enter "weakpassword" | No errors appear on page yet                                                                            | As expected    | Pass      |
| 4    | Click "Create my account"                                                                    | An error should appear, "Password must contain an uppercase letter, a number, and a special character." | As expected    | Pass      |
| 5    | Re-type a new password that is strong, "Password1!"                                          | No errors appear on page                                                                                | As expected    | Pass      |
| 6    | Click "Create my account"                                                                    | Account creation is succesful upon strong password.                                                     | As expected    | Pass      |

## [Cook: Edit Profile]
# As a cook, I want to edit my profile, so that prospective buyers can get to know me and my food. (AC2)
| Step | Step Details                                                                   | Expected Results         | Actual Results | Pass/Fail |
|------|--------------------------------------------------------------------------------|--------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                            | Site should open         | As expected    | Pass      |
| 2    | Navigate to "Log in" via nav bar  (localhost:8080/login)                       | Page should open         | As expected    | Pass      |
| 3    | Log in as a cook account (email = cook@test.com, password = password)          | Login is successful      | As expected    | Pass      |
| 4    | Open "Cook edit profile" page (localhost:8080/cookProfile)                     | Page should open         | As expected    | Pass      |
| 5    | Edit the bio and type "A passionate home cook, specialising in French cuisine" | No errors appear on page | As expected    | Pass      |
| 6    | Don't press "Save changes" and reload the page, open h2 console database       | Bio is not updated       | As expected    | Pass      |

## [Cook: Edit Profile]
# As a cook, I want to edit my profile, so that prospective buyers can get to know me and my food. (AC5)
| Step | Step Details                                                          | Expected Results                                                                                                                               | Actual Results | Pass/Fail |
|------|-----------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                   | Site should open                                                                                                                               | As expected    | Pass      |
| 2    | Navigate to "Log in" via nav bar  (localhost:8080/login)              | Page should open                                                                                                                               | As expected    | Pass      |
| 3    | Log in as a cook account (email = cook@test.com, password = password) | Login is successful                                                                                                                            | As expected    | Pass      |
| 4    | Open "Cook edit profile" page (localhost:8080/cookProfile)            | Page should open                                                                                                                               | As expected    | Pass      |
| 5    | Delete the first name, last name, and phone number fields             | No errors appear on page yet                                                                                                                   | As expected    | Pass      |
| 6    | Press "Save changes" and open h2 console database                     | Errors appear on page, "First name is required.", "Last name is required.", "Phone number is required.", and deletion is not saved to database | As expected    | Pass      |

## [User: Sign Up]
# As a new user, I want to sign up with my email, so that I can create an account. (AC4)
| Step  | Step Details | Expected Results | Actual Results | Pass/Fail |
|-------|--------------|------------------|----------------|-----------|
| 1     |              |                  |                |           |
| 2     |              |                  |                |           |
| 3     |              |                  |                |           |
| 4     |              |                  |                |           |
| 5     |              |                  |                |           |
| 6     |              |                  |                |           |


## [Cook: Edit Profile]
# As a cook, I want to edit my profile, so that prospective buyers can get to know me and my food. (AC3)
| Step  | Step Details | Expected Results | Actual Results | Pass/Fail |
|-------|--------------|------------------|----------------|-----------|
| 1     |              |                  |                |           |
| 2     |              |                  |                |           |
| 3     |              |                  |                |           |
| 4     |              |                  |                |           |
| 5     |              |                  |                |           |
| 6     |              |                  |                |           |


## [Cook: Edit Profile]
# As a cook, I want to edit my profile, so that prospective buyers can get to know me and my food. (AC4)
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