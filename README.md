# Personal Expense Tracker

A web-based Personal Expense Tracker built using Java and Spring Boot. It helps users manage their daily expenses and monitor their spending through a simple dashboard.

## Features

- Add new expenses.
- View all recorded expenses.
- Edit existing expenses.
- Delete expenses.
- Calculate total expenses.
- View monthly budget and remaining budget.
- Store expense records permanently using MySQL.

## Technologies Used

- Java 25
- Spring Boot 4.2.1
- Spring MVC
- Spring Data JPA
- MySQL
- Thymeleaf
- HTML and CSS
- Maven
- Visual Studio Code

## Project Structure

```text
expense-tracker/
├── src/
│   └── main/
│       ├── java/
│       │   └── Expense/Tracker/
│       │       ├── Expense.java
│       │       ├── ExpenseRepository.java
│       │       ├── ExpenseService.java
│       │       ├── DashboardController.java
│       │       └── ExpenseTrackerApplication.java
│       └── resources/
│           ├── static/
│           ├── templates/
│           │   ├── index.html
│           │   └── edit-expense.html
│           └── application.properties
└── pom.xml
```

## Database

MySQL is used to store expense records.

Database name: `expense_tracker`

The application uses Spring Data JPA to perform database operations.


## Screenshots

### Dashboard
![Dashboard](images/dashboard.png)

### Add Expense
![Add Expense](images/add-expense.png)

### Edit Expense
![Edit Expense](images/edit-expense.png)

## How to Run the Project

1. Install Java and MySQL.
2. Create a MySQL database named `expense_tracker`.
3. Configure your database credentials in `application.properties`.
4. Open the project in VS Code.
5. Run the application using:

```bash
./mvnw spring-boot:run
```

6. Open your browser and visit:

```text
http://localhost:8080/
```

## Learning Outcomes

- Understanding Java and Object-Oriented Programming.
- Building a web application using Spring Boot.
- Implementing MVC architecture.
- Connecting Java applications to MySQL.
- Performing CRUD operations using Spring Data JPA.

## Author

Shrishti Tiwari

B.Tech Computer Science (Hons.)