<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="vn.edu.hust.sis.model.StudentInformation" %>
<%@ page import="vn.edu.hust.sis.service.GradeService" %>
<%!
    private String esc(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Information System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<main class="app-shell">
    <section class="banner">
        <h1>Student Information System</h1>
    </section>

    <section class="content">
        <div class="title-row">
            <div>
                <h2>Student Information</h2>
                <p>Manage student scores and grade conversion.</p>
            </div>
            <div class="actions">
                <a class="button" href="${pageContext.request.contextPath}/students/new">+ Student</a>
                <a class="button" href="${pageContext.request.contextPath}/scores/new">+ Score</a>
            </div>
        </div>

        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>Id</th>
                    <th>Student Id</th>
                    <th>Student Name</th>
                    <th>Subject Name</th>
                    <th>Score 1</th>
                    <th>Score 2</th>
                    <th>Credit</th>
                    <th>Grade</th>
                    <th>Edit</th>
                </tr>
                </thead>
                <tbody>
                <%
                    List<StudentInformation> rows =
                            (List<StudentInformation>) request.getAttribute("studentInformation");
                    if (rows == null || rows.isEmpty()) {
                %>
                <tr>
                    <td colspan="9" class="empty">No student score has been added yet.</td>
                </tr>
                <%
                    } else {
                        for (StudentInformation row : rows) {
                %>
                <tr>
                    <td><%= row.getStudentScoreId() %></td>
                    <td><%= esc(row.getStudentCode()) %></td>
                    <td><%= esc(row.getStudentName()) %></td>
                    <td><%= esc(row.getSubjectName()) %></td>
                    <td><%= row.getScore1() %></td>
                    <td><%= row.getScore2() %></td>
                    <td><%= row.getCredit() %></td>
                    <td><span class="grade"><%= GradeService.convertToGrade(row.getScore1(), row.getScore2()) %></span></td>
                    <td>
                        <a class="edit-link" href="${pageContext.request.contextPath}/scores/edit?id=<%= row.getStudentScoreId() %>">Edit</a>
                    </td>
                </tr>
                <%
                        }
                    }
                %>
                </tbody>
            </table>
        </div>
    </section>
</main>
</body>
</html>
