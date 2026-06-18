package vn.edu.hust.sis.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.edu.hust.sis.dao.StudentDao;
import vn.edu.hust.sis.dao.StudentScoreDao;
import vn.edu.hust.sis.dao.SubjectDao;
import vn.edu.hust.sis.model.StudentScore;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;

@WebServlet("/scores/new")
public class ScoreServlet extends HttpServlet {
    private final StudentDao studentDao = new StudentDao();
    private final SubjectDao subjectDao = new SubjectDao();
    private final StudentScoreDao studentScoreDao = new StudentScoreDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("students", studentDao.findAll());
            request.setAttribute("subjects", subjectDao.findAll());
            request.getRequestDispatcher("/WEB-INF/views/score-form.jsp").forward(request, response);
        } catch (SQLException exception) {
            throw new ServletException("Can not load form data", exception);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        StudentScore score = new StudentScore();
        score.setStudentId(Integer.parseInt(request.getParameter("studentId")));
        score.setSubjectId(Integer.parseInt(request.getParameter("subjectId")));
        score.setScore1(new BigDecimal(request.getParameter("score1")));
        score.setScore2(new BigDecimal(request.getParameter("score2")));

        try {
            studentScoreDao.insert(score);
            response.sendRedirect(request.getContextPath() + "/home");
        } catch (SQLException exception) {
            throw new ServletException("Can not insert score", exception);
        }
    }
}
