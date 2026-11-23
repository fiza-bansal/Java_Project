package service;
import dao.*;
import model.*;
import java.time.LocalDateTime;
import java.util.List;
public class SubmissionService {
    private final TestCaseDAO testDAO=new TestCaseDAO();
    private final SubmissionDAO submissionDAO=new SubmissionDAO();
    private final ProgressDAO progressDAO=new ProgressDAO();
    private final ProblemDAO problemDAO=new ProblemDAO();
    private final CodeRunner runner=new CodeRunner();
    public String submit(int userId,int problemId,String source)throws Exception{
        Problem problem=problemDAO.findById(problemId).orElseThrow(()->new IllegalArgumentException("Problem not found."));
        List<TestCase> tests=testDAO.findByProblem(problemId);
        CodeRunner.Result result=runner.execute(source,tests);
        Submission s=new Submission(0,userId,problemId,source,"JAVA",result.getStatus(),result.getDetails(),LocalDateTime.now());
        submissionDAO.save(s);
        if(SubmissionStatus.ACCEPTED.equals(result.getStatus()))progressDAO.recordAccepted(userId,problemId,problem.getXp());
        return result.getStatus()+" - "+result.getDetails();
    }
}
