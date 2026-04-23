@smoke @ecommerce
Feature: Ecommerce Product API

Scenario: Verify product creation and deletion

Given user login to the API and generates the token 
When User calls AddPlaceAPI with POST request
Then API call got success with status code 201
And "message" in response body is "Product Added Successfully"

And User creates order
Then API call got success with status code 201

And User deletes the product
Then API call got success with status code 200