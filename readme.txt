# Bank Transaction System – Spring Boot

## Objective
To understand how database transactions work in Spring Boot using @Transactional
(Commit and Rollback).

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

## Project Structure
- controller – REST APIs
- service – Business logic with @Transactional
- repository – JPA repositories
- model – Entity classes

## Database Table
Account
- id
- name
- balance

## REST APIs

### Create Account
POST /bank/create

### Get Account
GET /bank/{id}

### Transfer Money
POST /bank/transfer?from={id}&to={id}&amount={value}

## Transaction Logic
- Deduct amount from sender
- Add amount to receiver
- If RuntimeException occurs, transaction is rolled back automatically

## Test Cases

### Success Case
Money is transferred successfully and committed to DB.

### Failure Case
If amount is greater than limit or insufficient balance occurs,
RuntimeException is thrown and database changes are rolled back.

## Screenshots
Screenshots folder contains:
- Successful transfer
- Failed transfer
- Rollback verification

## How to Run
1. Configure MySQL in application.properties
2. Run BankApplicationSystemApplication
3. Test APIs using Postman
``