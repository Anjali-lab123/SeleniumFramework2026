
@tag
Feature: Purchase order from Ecommerce Website
  I want to use this template for my feature file
  

  @tag1
  Scenario: Positive test of login
  
    Given Login in with username <name> and password <password>
    When product add to cart <productt>
    And click on checkout<productt>
    Then "Thankyou for the order." verify the success message

    Examples: 
      | name                 | password     | productt     |
      | anjalimodi@gmail.com | Anu_gk@22422 | ZARA COAT 3 |

