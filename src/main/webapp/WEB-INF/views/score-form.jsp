<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="vn.edu.hust.sis.model.Student" %>
<%@ page import="vn.edu.hust.sis.model.StudentScore" %>
<%@ page import="vn.edu.hust.sis.model.Subject" %>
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
<%
    StudentScore score = (StudentScore) request.getAttribute("score");
    String formTitle = (String) request.getAttribute("formTitle");
    String formAction = (String) request.getAttribute("formAction");
    String submitText = (String) request.getAttribute("submitText");

    if (formTitle == null) {
        formTitle = "Add Score";
    }
    if (formAction == null) {
        formAction = request.getContextPath() + "/scores/new";
    }
    if (submitText == null) {
        submitText = "Save Score";
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= esc(formTitle) %></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<main class="form-shell">
    <section class="form-panel">
        <div class="form-head">
            <h1><%= esc(formTitle) %></h1>
            <a href="${pageContext.request.contextPath}/home">Back</a>
        </div>

        <form action="<%= esc(formAction) %>" method="post">
            <%
                if (score != null) {
            %>
            <input type="hidden" name="studentScoreId" value="<%= score.getStudentScoreId() %>">
            <%
                }
            %>

            <label>
                Student
                <select name="studentId" required>
                    <%
                        List<Student> students = (List<Student>) request.getAttribute("students");
                        if (students != null) {
                            for (Student student : students) {
                                boolean selected = score != null && score.getStudentId() == student.getStudentId();
                    %>
                    <option value="<%= student.getStudentId() %>" <%= selected ? "selected" : "" %>>
                        <%= esc(student.getStudentCode() + " - " + student.getFullName()) %>
                    </option>
                    <%
                            }
                        }
                    %>
                </select>
            </label>

            <label>
                Subject
                <select name="subjectId" required>
                    <%
                        List<Subject> subjects = (List<Subject>) request.getAttribute("subjects");
                        if (subjects != null) {
                            for (Subject subject : subjects) {
                                boolean selected = score != null && score.getSubjectId() == subject.getSubjectId();
                    %>
                    <option value="<%= subject.getSubjectId() %>" <%= selected ? "selected" : "" %>>
                        <%= esc(subject.getSubjectCode() + " - " + subject.getSubjectName()) %>
                    </option>
                    <%
                            }
                        }
                    %>
                </select>
            </label>

            <div class="score-grid">
                <label>
                    Score 1
                    <input type="number" name="score1" min="0" max="10" step="0.01"
                           value="<%= score == null ? "" : score.getScore1() %>" required>
                </label>

                <label>
                    Score 2
                    <input type="number" name="score2" min="0" max="10" step="0.01"
                           value="<%= score == null ? "" : score.getScore2() %>" required>
                </label>
            </div>

            <button type="submit"><%= esc(submitText) %></button>
        </form>
    </section>
</main>
</body>
</html>
