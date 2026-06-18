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

@WebServlet("/scores/edit")
public class ScoreEditServlet extends HttpServlet {
    private final StudentDao studentDao = new StudentDao();
    private final SubjectDao subjectDao = new SubjectDao();
    private final StudentScoreDao studentScoreDao = new StudentScoreDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int studentScoreId = Integer.parseInt(request.getParameter("id"));
            StudentScore score = studentScoreDao.findById(studentScoreId);

            if (score == null) {
                response.sendRedirect(request.getContextPath() + "/home");
                return;
            }

            request.setAttribute("score", score);
            request.setAttribute("students", studentDao.findAll());
            request.setAttribute("subjects", subjectDao.findAll());
            request.setAttribute("formTitle", "Edit Score");
            request.setAttribute("formAction", request.getContextPath() + "/scores/edit");
            request.setAttribute("submitText", "Update Score");
            request.getRequestDispatcher("/WEB-INF/views/score-form.jsp").forward(request, response);
        } catch (NumberFormatException exception) {
            response.sendRedirect(request.getContextPath() + "/home");
        } catch (SQLException exception) {
            throw new ServletException("Can not load score", exception);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        StudentScore score = new StudentScore();
        score.setStudentScoreId(Integer.parseInt(request.getParameter("studentScoreId")));
        score.setStudentId(Integer.parseInt(request.getParameter("studentId")));
        score.setSubjectId(Integer.parseInt(request.getParameter("subjectId")));
        score.setScore1(new BigDecimal(request.getParameter("score1")));
        score.setScore2(new BigDecimal(request.getParameter("score2")));

        try {
            studentScoreDao.update(score);
            response.sendRedirect(request.getContextPath() + "/home");
        } catch (SQLException exception) {
            throw new ServletException("Can not update score", exception);
        }
    }
}
