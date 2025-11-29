@priceoption
Feature: Price Option module

Background: user is in Price option module

Scenario: Enter valid detials for all module
When User enter valid vehicle data and click next
And User enter valid insurance data and click next
And User enter valid product data and click next
And select valid price option
Then System navigates to send quoto

Scenario: Enter invalid detials for all module
When User enter invalid vehicle data and click next
And User enter invalid insurance data and click next
And User enter invalid product data and click next
Then System display error message for price Option