Project Name: TaskManager Web Application
Description:

TaskManager is a fully functional web application built using Java Spring Boot and Thymeleaf that allows users to manage tasks efficiently. The application includes user registration, login with secure password encryption, task creation, update, deletion, and status management. It also provides role-based access, allowing administrators to manage users and tasks while standard users can view and update their own tasks.

Key Features:

User Management:

Registration with encrypted password storage using BCrypt.

Role-based authentication (Admin/User) for secure access.

View list of all registered users (Admin-only).

Task Management:

Create new tasks with details like name, description, start date, end date, priority, and status.

Edit and update existing tasks.

Delete tasks with confirmation prompt.

Mark tasks as completed.

Display all tasks in a tabular format with clear indicators for status.

Security:

User login with Spring Security.

Form-based authentication with custom login page.

Role-based authorization to restrict access to specific pages (Admin vs. User).

UI/UX:

Responsive UI using Bootstrap 5.

Header navigation bar showing relevant menu items based on login status.

User-friendly forms and alerts for feedback on actions like create, update, and delete.

Tech Stack:

Backend: Java, Spring Boot, Spring MVC, Spring Security

Frontend: HTML, CSS, Bootstrap 5, Thymeleaf

Database: MySQL (CRUD operations using JPA/Hibernate)

Other Tools: ModelMapper for DTO-Entity mapping, Lombok for boilerplate reduction

Additional Notes:

Follows MVC architecture for maintainable code.

Implements DTO pattern to separate presentation and database layers.

Secure password handling using BCryptPasswordEncoder.

Real-time task status updates for better task tracking.
