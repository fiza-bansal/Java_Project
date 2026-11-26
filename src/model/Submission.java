package model;
import java.time.LocalDateTime;
public class Submission {
    private int submissionId,userId,problemId;
    private String sourceCode,status,language,details;
    private LocalDateTime submittedAt;
    
    public Submission(int id,int userId,int problemId,String code,String language,String status,String details,LocalDateTime at){
        this.submissionId=id;
        this.userId=userId;
        this.problemId=problemId;
        this.sourceCode=code;
        this.language=language;
        this.status=status;
        this.details=details;
        this.submittedAt=at;
    }
    public int getSubmissionId(){
    	return submissionId;
    	} 
    public int getUserId(){
    	return userId;
    	}
    public int getProblemId(){
    	return problemId;
    	}
    public String getSourceCode(){
    	return sourceCode;
    	}
    public String getLanguage(){
    	return language;
    	} 
    public String getStatus(){
    	return status;
    	}
    public String getDetails(){
    	return details;
    	} 
    public LocalDateTime getSubmittedAt(){
    	return submittedAt;
    	}
}
