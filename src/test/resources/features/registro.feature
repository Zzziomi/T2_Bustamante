Feature: User Registration

  Scenario: Successful registration with valid data
    Given the user navigates to the register page
    When the user fills the form with first name "Xiomara", last name "Bustamante", email "i202316554@cibertec.pe", phone "904685922" and password "Test@12345"
    And accepts the privacy policy
    And clicks on continue
    Then the registration should be successful with message "Your Account Has Been Created!"