Feature: User registration

  Background:
    Given the user is on registration page

    Scenario: Create user with valid details
      When the user fills in vaild registration details
      And accept terms and condition
      And accept age over eighteen
      And accept code of ethics
      And submit the registration form
      Then Success message should be shown

      Scenario Outline: Create user with incorrect input
        When the user fills in registration details with last name "<lastName>" and confirms password "<confirmPassword>"
        And accept terms and condition
        And accept age over eighteen
        And accept code of ethics
        And submit the registration form
        Then an error message contaning "<errorMessage>" should be shown

        Examples:
          | lastName | confirmPassword | errorMessage           |
          |          | Right12345      | Last Name is required  |
          | Osman    | Wrong12345      | Password did not match |


        Scenario: Create user without accepting term and conditions
          When the user fills in vaild registration details
          And accept age over eighteen
          And accept code of ethics
          And submit the registration form
          Then an errorMessage should be shown

