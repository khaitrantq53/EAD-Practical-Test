# Student Information System

Java EE practical test implementation for the SIS assignment.

## Features

- Create entity classes: `Student`, `Subject`, `StudentScore`.
- Insert student from website.
- Insert score for a student and subject from website.
- Display joined student information.
- Convert weighted score to grade using `0.3 * score1 + 0.7 * score2`.

## Database

Create and seed MySQL database:

```bash
mysql -u root -p < database/schema.sql
```

Default connection settings:

- URL: `jdbc:mysql://localhost:3306/sis?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true`
- User: `root`
- Password: empty

You can override them with environment variables:

```bash
export SIS_DB_URL="jdbc:mysql://localhost:3306/sis?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
export SIS_DB_USER="root"
export SIS_DB_PASSWORD="your_password"
```

## Run

```bash
mvn clean package
mvn jetty:run
```

Open:

```text
http://localhost:8080/sis/
```

The generated deployable file is:

```text
target/sis.war
```
