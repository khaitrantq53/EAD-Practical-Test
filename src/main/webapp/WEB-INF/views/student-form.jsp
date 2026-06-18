<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<main class="form-shell">
    <section class="form-panel">
        <div class="form-head">
            <h1>Add Student</h1>
            <a href="${pageContext.request.contextPath}/home">Back</a>
        </div>

        <form action="${pageContext.request.contextPath}/students/new" method="post">
            <label>
                Student Id
                <input type="text" name="studentCode" maxlength="20" required>
            </label>

            <label>
                Student Name
                <input type="text" name="fullName" maxlength="100" required>
            </label>

            <label>
                Address
                <input type="text" name="address" maxlength="255">
            </label>

            <button type="submit">Save Student</button>
        </form>
    </section>
</main>
</body>
</html>
