@productdata
Feature: Enter Product data

Background: User is in product page

Scenario: User enter valid product data
When User select valid start data and select valid insurance sum
And  select valid Damage Insurance and select valid Optional Products
And click next with valid product data
Then System navigates to next price option module

Scenario: User enter invalid product data
When User select invalid start data and select valid insurance sum
And  select invalid Damage Insurance and select invalid Optional Products
And click next with invalid product data
Then System display error message for product data