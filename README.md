# BankNotificationAPI

## 1. Challenge
The challenge involves implementing a generic Restful API for managing bank accounts.

## 2. Technologies
* Java 21 (OpenJDK)
* Maven (4.0.0)
* Springboot (4.0.4)
* H2 Database
* Docker

## 3. Summary
The solution was built to work as simply as possible, and also meet the requirements requested by the challenge.

### 3.1 Description
BankNotificationAPI allows the data manipulation of accounts, allowing creation, deposits, withdrawals and fund transfers, following a classic layered architecture (Controller, Service, Repository, etc.).

### 3.2 Documentation
The project includes Swagger, which facilitates viewing the endpoints.

### 3.3 Setup
```
# build and run
docker-compose up --build

# close
docker-compose down
```