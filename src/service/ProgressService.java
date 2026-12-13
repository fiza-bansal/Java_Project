
package service;

import dao.ProgressDAO;
import dao.SubmissionDAO;
import dao.ProblemDAO;

import model.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProgressService {

    private final ProgressDAO progressDAO = new ProgressDAO();
    private final SubmissionDAO submissionDAO = new SubmissionDAO();
    private final ProblemDAO problemDAO = new ProblemDAO();

    // Retrieves the user's progress.
    public UserProgress getProgress(int userId) throws SQLException {

        return progressDAO.getProgress(userId);
    }

    // Retrieves the user's submission history.
    public List<Submission> history(int userId) throws SQLException {

        return submissionDAO.findByUser(userId);
    }

    // Marks a problem as solved and awards XP only once.
    public boolean markSolved(int userId, int problemId)
            throws SQLException {

        Optional<Problem> problem = problemDAO.findById(problemId);

        if (problem.isEmpty()) {
            throw new IllegalArgumentException("Problem not found.");
        }

        int xp = problem.get().getXp();

        return progressDAO.recordSolved(userId, problemId, xp);
    }
}

