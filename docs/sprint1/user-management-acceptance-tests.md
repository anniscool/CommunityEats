# Acceptance Tests for User Management Epic
The structure of this file is: there is 1 table per user story, with the user story being the title just above the table. All acceptance tests covered under the user management epic can be found below.


## [User: Sign Up]
# As a new user, I want to sign up with my email, so that I can create an account. (AC1)
| Step | Step Details                                                                                                                                                             | Expected Results                             | Actual Results | Pass/Fail |
|------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                                                                      | Site should open                             | As expected    | Pass      |
| 2    | Click "Sign up" tab from navbar                                                                                                                                          | Page should open                             | As expected    | Pass      |
| 3    | Enter these inputs: first name = "John", last name = "Doe", email = "johndoe@hotmail.com", phone number = "0412345678", password = "Password1!", tick "Sign up as buyer" | Expected that users enter valid inputs.      | As expected    | Pass      |
| 4    | Select checkbox to agree to terms and privacy policy                                                                                                                     | Expected that users select checkbox          | As expected    | Pass      |
| 5    | Click "Create my account"                                                                                                                                                | Users should be redirected to login page     | As expected    | Pass      |
| 6    | Login with the email and password made during signup                                                                                                                     | Should be redirected to buyer dashboard page | As expected    | Pass      |

## [User: Sign Up]
# As a new user, I want to sign up with my email, so that I can create an account. (AC1)
| Step | Step Details                                                                                                                                                            | Expected Results                                                                       | Actual Results | Pass/Fail |
|------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                                                                     | Site should open                                                                       | As expected    | Pass      |
| 2    | Click "Sign up" tab from navbar                                                                                                                                         | Page should open                                                                       | As expected    | Pass      |
| 3    | Enter these inputs: first name = "Jane", last name = "Doe", email = "janedoe@hotmail.com", phone number = "0412345678", password = "Password1!", tick "Sign up as cook" | Expected that users enter valid inputs, and additional address field appears for cooks | As expected    | Pass      |
| 4    | In address fields, input: street = "123 Collins St", postcode = "3000", state = "VIC"                                                                                   | Expected that valid input is entered                                                   | As expected    | Pass      |
| 5    | Select checkbox to agree to terms and privacy policy                                                                                                                    | Expected that users select checkbox                                                    | As expected    | Pass      |
| 6    | Click "Create my account"                                                                                                                                               | Users should be redirected to login page                                               | As expected    | Pass      |
| 7    | Login with the email and password made during signup                                                                                                                    | Should be redirected to cook dashboard page                                            | As expected    | Pass      |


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
| Step | Step Details                                                                                                                                                        | Expected Results                                                                             | Actual Results | Pass/Fail |
|------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                                                                 | Site should open                                                                             | As expected    | Pass      |
| 2    | Click "Sign up" tab from navbar                                                                                                                                     | Page should open                                                                             | As expected    | Pass      |
| 3    | Enter these inputs: first name = "John", last name = "Doe", email = "buyer@test.com", phone number = "0412345678", password = "Password1!", tick "Sign up as buyer" | No errors appears on page yet                                                                | As expected    | Pass      |
| 4    | Click "Create my account"                                                                                                                                           | An error should appear, "An account with this email already exists". Account is not created. | As expected    | Pass      |
| 5    | Use a new email that is not currently in use  (email = "johndoe@gmail.com")                                                                                         | No errors appear on page                                                                     | As expected    | Pass      |
| 6    | Click "Create my account"                                                                                                                                           | Account creation is successful upon use of a new email.                                      | As expected    | Pass      |

## [User: Sign Up]
# As a new user, I want to sign up with my email, so that I can create an account. (AC3)
| Step | Step Details                                                                                                                                                             | Expected Results                                                                                        | Actual Results | Pass/Fail |
|------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                                                                      | Site should open                                                                                        | As expected    | Pass      |
| 2    | Click "Sign up" tab from navbar                                                                                                                                          | Page should open                                                                                        | As expected    | Pass      |
| 3    | Enter these inputs: first name = "John", last name = "Doe", email = "johndoe@email.com", phone number = "0412345678", password = "weakpassword", tick "Sign up as buyer" | No errors appear on page yet                                                                            | As expected    | Pass      |
| 4    | Click "Create my account"                                                                                                                                                | An error should appear, "Password must contain an uppercase letter, a number, and a special character." | As expected    | Pass      |
| 5    | Re-type a new password that is strong, "Password1!"                                                                                                                      | No errors appear on page                                                                                | As expected    | Pass      |
| 6    | Click "Create my account"                                                                                                                                                | Account creation is succesful upon strong password.                                                     | As expected    | Pass      |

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
| Step | Step Details                                                                                                                                                       | Expected Results                               | Actual Results | Pass/Fail |
|------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------|------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                                                                                                                | Site should open                               | As expected    | Pass      |
| 2    | Click "Sign up" tab from navbar                                                                                                                                    | Page should open                               | As expected    | Pass      |
| 3    | Enter these inputs: first name = "John", last name = "Doe", email = "invalid@email", phone number = "0412345678", password = "Password1!", tick "Sign up as buyer" | Expected that users enter valid inputs.        | As expected    | Pass      |
| 4    | Select checkbox to agree to terms and privacy policy                                                                                                               | Expected that users select checkbox            | As expected    | Pass      |
| 5    | Click "Create my account"                                                                                                                                          | Error appears on page, "Must be a valid email" | As expected    | Pass      |
                                                                                                                                                                    


## [Cook: Edit Profile]
# As a cook, I want to edit my profile, so that prospective buyers can get to know me and my food. (AC3)
| Step | Step Details                                                          | Expected Results                                                     | Actual Results | Pass/Fail |
|------|-----------------------------------------------------------------------|----------------------------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                   | Site should open                                                     | As expected    | Pass      |
| 2    | Navigate to "Log in" via nav bar  (localhost:8080/login)              | Page should open                                                     | As expected    | Pass      |
| 3    | Log in as a cook account (email = cook@test.com, password = password) | Login is successful                                                  | As expected    | Pass      |
| 4    | Open "Cook edit profile" page (localhost:8080/cookProfile)            | Page should open                                                     | As expected    | Pass      |
| 5    | Delete the bio, and press "Save changes"                              | Changes should save; bio is now deleted from database and website UI | As expected    | Pass      |



## [Cook: Edit Profile]
# As a cook, I want to edit my profile, so that prospective buyers can get to know me and my food. (AC4)
| Step | Step Details                                                          | Expected Results                                    | Actual Results | Pass/Fail |
|------|-----------------------------------------------------------------------|-----------------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                                                   | Site should open                                    | As expected    | Pass      |
| 2    | Navigate to "Log in" via nav bar  (localhost:8080/login)              | Page should open                                    | As expected    | Pass      |
| 3    | Log in as a cook account (email = cook@test.com, password = password) | Login is successful                                 | As expected    | Pass      |
| 4    | Open "Cook edit profile" page (localhost:8080/cookProfile)            | Page should open                                    | As expected    | Pass      |
| 5    | Paste 301 characters into the bio field, press "Save changes"         | Error appears, "Bio must be 300 characters or less" | As expected    | Pass      |
| 6    | Reload the page and open h2 console database                          | Bio is unchanged in the database                    | As expected    | Pass      |
## [Returning User: Login]
# As a returning user, I want to log into my account so that I can use the CommunityEats platform. (AC1)
| Step  | Step Details                                       | Expected Results                   | Actual Results | Pass/Fail |
|-------|----------------------------------------------------|------------------------------------|----------------|-----------|
| 1     | Open localhost:8080                                | Homepage should be visible         | As expected    | Pass      |
| 2     | Click "Login"                                      | Login page should be displayed     | As expected    | Pass      |
| 3     | Enter email and password (cook@test.com, password) | Login is successful                | As expected    | Pass      |
| 4     | Be directed to cook dashboard                      | User is directed to cook dashboard | As expected    | Pass      |


## [Returning User: Login]
# As a returning user, I want to log into my account so that I can use the CommunityEats platform. (AC2)
| Step  | Step Details                                          | Expected Results               | Actual Results | Pass/Fail |
|-------|-------------------------------------------------------|--------------------------------|----------------|-----------|
| 1     | Open localhost:8080                                   | Homepage should be visible     | As expected    | Pass      |
| 2     | Click "Login"                                         | Login page should be displayed | As expected    | Pass      |
| 3     | Enter email and  wrong password (cook@test.com, pass) | Login is unsuccessful          | As expected    | Pass      |
| 4     | Enter correct details                                 | Login is successful            | As expected    | Pass      |


## [Returning User: Login]
# As a returning user, I want to log into my account so that I can use the CommunityEats platform. (AC3)
| Step  | Step Details                                    | Expected Results               | Actual Results | Pass/Fail |
|-------|-------------------------------------------------|--------------------------------|----------------|-----------|
| 1     | Open localhost:8080                             | Homepage should be visible     | As expected    | Pass      |
| 2     | Click "Login"                                   | Login page should be displayed | As expected    | Pass      |
| 3     | Enter wrong email and password (cook, password) | Login is unsuccessful          | As expected    | Pass      |
| 4     | Enter correct details                           | Login is successful            | As expected    | Pass      |


## [Returning User: Login]
# As a returning user, I want to log into my account so that I can use the CommunityEats platform. (AC4)
| Step  | Step Details                                      | Expected Results               | Actual Results | Pass/Fail |
|-------|---------------------------------------------------|--------------------------------|----------------|-----------|
| 1     | Open localhost:8080                               | Homepage should be visible     | As expected    | Pass      |
| 2     | Click "Login"                                     | Login page should be displayed | As expected    | Pass      |
| 3     | Enter wrong email and wrong password (cook, pass) | Login is unsuccessful          | As expected    | Pass      |
| 4     | Enter correct details                             | Login is successful            | As expected    | Pass      |

## [Cook: Cuisine Specialities on Profile]
# As a Cook I want to Add my cuisine specialities to my profile, So that Buyers know what cuisine I sell. (AC1)
| Step | Step Details                 | Expected Results                          | Actual Results | Pass/Fail |
|------|------------------------------|-------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080          | Homepage should be visible                | As expected    | Pass      |
| 2    | Click "Login"                | Login page should be displayed            | As expected    | Pass      |
| 3    | Login as Cook                | Login is successful                       | As expected    | Pass      |
| 4    | Select cuisine from dropdown | Cuisine is selected                       | As expected    | Pass      |
| 5    | Click "Save"                 | Selected cuisine is relflected on profile | As expected    | Pass      |

## [Cook: Cuisine Specialities on Profile]
# As a Cook I want to Add my cuisine specialities to my profile, So that Buyers know what cuisine I sell. (AC2)
| Step | Step Details                 | Expected Results                              | Actual Results | Pass/Fail |
|------|------------------------------|-----------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080          | Homepage should be visible                    | As expected    | Pass      |
| 2    | Click "Login"                | Login page should be displayed                | As expected    | Pass      |
| 3    | Login as Cook                | Login is successful                           | As expected    | Pass      |
| 4    | Select cuisine from dropdown | Cuisine is selected                           | As expected    | Pass      |
| 5    | Do not click "Save"          | Selected cuisine is not relflected on profile | As expected    | Pass      |

## [User: Logout]
# As a Logged-in user, I want to log out of my account, So that my account stays secure when I'm not using it. (AC1)
| Step | Step Details                 | Expected Results                              | Actual Results | Pass/Fail |
|------|------------------------------|-----------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080          | Homepage should be visible                    | As expected    | Pass      |
| 2    | Click "Login"                | Login page should be displayed                | As expected    | Pass      |
| 3    | Login as Cook                | Login is successful                           | As expected    | Pass      |
| 4    | Select cuisine from dropdown | Cuisine is selected                           | As expected    | Pass      |

## [User: Logout]
# As a Logged-in user, I want to log out of my account, So that my account stays secure when I'm not using it. (AC2)
| Step | Step Details                 | Expected Results             | Actual Results | Pass/Fail |
|------|------------------------------|------------------------------|----------------|-----------|
| 1    | Open localhost:8080          | Logout button is not visible | As expected    | Pass      |


## [User: Logout]
# As a Logged-in user, I want to log out of my account, So that my account stays secure when I'm not using it. (AC2)
| Step | Step Details                               | Expected Results                              | Actual Results | Pass/Fail |
|------|--------------------------------------------|-----------------------------------------------|----------------|-----------|
| 1    | Open localhost:8080                        | Homepage should be visible                    | As expected    | Pass      |
| 2    | Type /buyerDashboard to the end of the url | Login page should be displayed                | As expected    | Pass      |