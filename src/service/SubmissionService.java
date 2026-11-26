package service;

import dao.SubmissionDAO;
import model.Submission;
import model.SubmissionStatus;

import java.time.LocalDateTime;

public class SubmissionService {

    private final SubmissionDAO submissionDAO = new SubmissionDAO();

    public String submit(int userId, int problemId, String source)
            throws Exception {

        Submission s = new Submission(
                0,
                userId,
                problemId,
                source,
                "JAVA",
                SubmissionStatus.SUBMITTED,
                "Code submitted successfully.",
                LocalDateTime.now()
        );

        submissionDAO.save(s);

        return "Code submitted successfully.";
    }
}
