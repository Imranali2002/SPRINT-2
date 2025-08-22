Feature: Registration

  Scenario Outline: Register a new user
    Given I am on the registration page
    When I enter registration details "<first>" "<last>" "<phone>" "<email>" "<addr>" "<city>" "<state>" "<zip>" "<user>" "<pass>"
    Then I should see the registration success page

    Examples:
      | first  | last   | phone      | email                 | addr    | city    | state        | zip    | user        | pass      |
      | Imran  | Ali    | 1234567890 | imran.ali@test.com    | Behala  | Kolkata | West Bengal  | 700060 | imranali    | imran123  |
      | Ayaan  | Ali    | 9876543210 | ayaan.ali@test.com    | Behala  | Kolkata | West Bengal  | 700060 | ayaanali    | ayaan123  |
      | Yakub  | Ali    | 5556667777 | yakub.ali@test.com    | Behala  | Kolkata | West Bengal  | 700060 | yakubali    | yakub123  |
