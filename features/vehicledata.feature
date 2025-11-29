@vehicledata
Feature: Enter Vehicle data

Background: user is in Vehicle data page

Scenario: User enter valid vehile data
When User select make 
And select model 
And enter valid Cylinder Capacity "1798" 
And enter valid Engine Performance"103" 
And select valid date of manufactor
And select number of seat 
And enter valid list price "22500"
And enter valid Annual Mileage "12000" 
And click next with valid data
Then System navigate to next page

Scenario: User enter invalid vehile data
When User select make and select model 
And enter invalid Cylinder Capacity "-1500" and enter invalid Engine Performance"-103" 
And select invalid date of manufactor and select number of seat 
And enter invalid list price "abcd" and enter invalid Annual Mileage "-12000" 
And click next with invalid data
Then System display error message