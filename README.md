Implemetation of IPL team and player

- implemented eureka as the common R&D server
- implemented config-server for common properties for all the microservices
- implemented admin-server to fetch the details like health, info etc. related to all the microservice from a common place
- implemented ipl-team service where all the teams are registered
- implemented ipl-player service where each new player will be registered within a ipl-team, here used feign client for interaction between the microservices
- implemented api-gateway as a common entry and exit point in the application, no need to worry about which microservice is at which port, it will redirect it to appropriate microservice with the help of eureka server
- implemented circuit breaker so that when ipl-team(producer) is down then ipl-player(consumer) will not unnecessarily hit the ipl-team again and again
- implemented ELK stack where all the logs from the applicaion are dispayed using kibana ui
