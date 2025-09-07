# Optimizing code using SOLID principles

## Description:
This is the project to learn refactoring and optimizing
principles of code. Task solved as course task for 
`Synergy University`.

## Problems :

1) *Single responsibility principle*

The `OrderProcessor` class performs too many 
operations related to order processing: 
sending emails, updating stock in the 
warehouse, generating an invoice, and 
updating the delivery status. These 
operations can be separated 
into separate classes.

2) *Inversion of Control Principle*

The `OrderProcessor` class has a hard 
dependency on a concrete implementation 
of methods for sending emails, updating 
stock, etc. This makes it less 
flexible and harder to test.

3) *Bad Method and Variable Names*

The names of methods and variables in 
a class are not informative and do 
not convey their purpose.

4) *Comments*

Creating comments for classes and methods

## Task :

*Apply refactoring principles such as:*

- Avoiding code duplication by separating 
  repetitive sections into separate methods or classes
- Breaking long methods into smaller, more 
  understandable ones to improve code readability
- Applying `SOLID` principles to create a more 
  flexible and extensible architecture
- Improving code readability by using meaningful 
  variable and method names and adding comments 
  to complex sections of code
- Removing dead code by removing unused 
  variables, methods, and imports

*Testing the code after each refactoring step*

*Writing method comments as `JavaDoc`*

*Using code analysis tools and profilers to 
identify bottlenecks and performance issues*

## Author : Maxim Kalugin