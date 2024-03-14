
TODO:
You have to register an customer first before you can start using it  - implement this

# Logging
Logback is default logging for Springboot. To configure it we created the file
resources/logback-spring.xml
where we configured logging for two profiles, dev and production





#curl -H 'Content-Type: application/json' \
#-d '{ "title":"foo","body":"bar", "id": 1}' \
#-X POST \
#localhost:8080/invoice

curl -H 'Content-Type: application/json' \
-X POST \
localhost:8080/invoice

## Customer
### GET
curl -v http://localhost:8080/customer

### POST
curl -H 'Content-Type: application/json' \
-X POST \
localhost:8080/customer

curl -H 'Content-Type: application/json' \
-d '{ "title":"foo","body":"bar", "id": 1}' \
-X POST \
localhost:8080/invoice

## Contract
### GET
curl -v http://localhost:8080/contract
curl -H 'Content-Type: application/json' \
-d '{ "title":"foo","body":"bar", "id": 1}' \
-X POST \
localhost:808000/contract


#  Resource server

![img.png](img.png)



Can you generete a Keycloak configuration 
where we will 
realm: invoice
clients: invoice-app
Roles: Admin, Read only, Read/Write,Approver
Create test users for each Roles format like test_<role> e.g test_admin, ... and password exacltly the same as username. (it's ok only for test and no production at all)
Will use inbuilt login form from keycloak and the redirection in this case should be localhost:4200 (angular app) 
