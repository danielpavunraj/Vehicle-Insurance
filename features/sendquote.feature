@sendquote
Feature: Send Quote module

Background: user is in Send Quote module

Scenario: Enter valid detials for all module
When User enter valid vehicle data and and  insurance data and product data click next
And select valid price option and click next
And enter valid data for mail and click send
Then System displayed completed messgage

Scenario: Enter invalid detials for all module
When User enter invalid vehicle data and and  insurance data and product data click next
And select invalid price option and click next
And enter invalid data for mail and click send
Then System displayed error messgage for send quote