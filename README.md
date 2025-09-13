# User Password Migrator

Tool to migrate plain-text passwords from a legacy database to **BCrypt** hashed passwords.
Built with **Java 17** and **Maven**.

---

## 🚀 How to Run

### 1. Build
```bash
mvn clean package
```

### 2. Configure
Set up your database connection in `application.properties`:
```properties
# Configure your database connection
db.url=jdbc:mysql://localhost:3306/your_database
db.username=your_username
db.password=your_password
```

### 3. Execute
```bash
java -jar target/user-password-migrator-1.0-SNAPSHOT-jar-with-dependencies.jar
```