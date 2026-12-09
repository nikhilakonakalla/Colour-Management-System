# Colour Management System

A simple web-based CRUD application developed using Java, JDBC, Servlets, JSP, and MySQL to manage colour details.

## Project Overview

The Colour Management System allows users to add, view, update, and delete colour records. Each colour record contains a colour name and its corresponding hexadecimal colour code.

## Technologies Used

- Java (JDK 17)
- JDBC
- Java Servlets
- JSP
- MySQL
- HTML and CSS
- Apache Tomcat
- IntelliJ IDEA

## Features

- Add new colours
- View the list of colours
- Update existing colour details
- Delete colour records
- Store and retrieve data using MySQL
- 
## Screenshots
### Colour List
![Colour List](colour-list.png)
### Add Colour
![Add Colour](add-colour.png)
### Edit Colour
![Edit Colour](edit-colour.png)
### Delete Colour
![Delete Colour](delete-colour.png)

## Project Architecture

The application follows the MVC (Model-View-Controller) approach.

- **Model:** Colour.java
- **DAO / Database:** Database operations using JDBC
- **Controller:** Java Servlets
- **View:** JSP pages

## Database

Create a MySQL database named `colourdb` and configure your database connection details in `DBUtil.java`.

**Note:** Update the database username and password according to your local MySQL configuration. Do not upload actual database credentials to GitHub.

## Author

Konakalla Nikhila

GitHub: https://github.com/nikhilakonakalla
