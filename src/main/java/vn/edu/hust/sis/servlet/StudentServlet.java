package vn.edu.hust.sis.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.edu.hust.sis.dao.StudentDao;
import vn.edu.hust.sis.model.Student;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/students/new")
public class StudentServlet extends HttpServlet {
    private final StudentDao studentDao = new StudentDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        Student student = new Student();
        student.setStudentCode(request.getParameter("studentCode"));
        student.setFullName(request.getParameter("fullName"));
        student.setAddress(request.getParameter("address"));

        try {
            studentDao.insert(student);
            response.sendRedirect(request.getContextPath() + "/home");
        } catch (SQLException exception) {
            throw new ServletException("Can not insert student", exception);
        }
    }
}
