Feature: Adactin Hotel Booking

Scenario: Book hotel successfully

Given user is on adactin page
When user login using excel data
And user search hotel using excel data
Then user validates select hotel page
And user select hotel radio button
And user click continue button
Then user enters booking details using excel data
And user clicks book now
And user clicks my itinerary button