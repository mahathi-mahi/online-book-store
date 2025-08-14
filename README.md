# Online Book Store (Java + JSP/Servlets + MySQL)

Minimal servlet-based app to list and search books.

## Setup
1. Create DB & table (or run `bookstore_db.sql`):
   ```sql
   CREATE DATABASE bookstore_db;
   USE bookstore_db;
   CREATE TABLE books (
     id INT PRIMARY KEY AUTO_INCREMENT,
     title VARCHAR(150) NOT NULL,
     author VARCHAR(100) NOT NULL,
     price DECIMAL(10,2) NOT NULL
   );
   INSERT INTO books(title, author, price) VALUES
   ('Clean Code', 'Robert C. Martin', 450.00),
   ('Effective Java', 'Joshua Bloch', 550.00),
   ('Design Patterns', 'GoF', 600.00);
   ```
2. Update DB credentials in `DB.java`.
3. Build with any servlet container (Tomcat/Jetty). Example (Tomcat):
   - Put `.java` files under `WEB-INF/classes` after compiling, or use an IDE (Eclipse/IntelliJ) with a Dynamic Web Project.
   - Map servlet via `@WebServlet("/books")` (already done).
   - Place `web/index.jsp` and `web/style.css` in the web root of your WAR.
