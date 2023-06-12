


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

