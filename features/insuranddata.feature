@insurancedata
Feature: Enter Insurance Data
Background: user is in insurance data module

Scenario: User enter valid insurance data
When User enter valid First Name "Durga" and enter valid last name "Daniel"
And select valid dob and select valid country
And enter valid zipcode "77531" and select valid occupation and select valid hobbies
And click next with valid insurant data
Then System navigates to next product data module

Scenario: User enter invalid insurance data
When User enter invalid First Name "1234" and enter invalid last name "@#$%"
And select invalid dob and select invalid country
And enter invalid zipcode "asdf@#" and select invalid occupation and select invalid hobbies
And click next with invalid insurant data
Then System display error message for insurance data
