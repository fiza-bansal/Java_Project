package model;
public class TestCase {
    private int testCaseId, problemId;
    private String input, expectedOutput;
    private boolean sample;
    public TestCase(int id,int problemId,String input,String expectedOutput,boolean sample){
        this.testCaseId=id; this.problemId=problemId; this.input=input;
        this.expectedOutput=expectedOutput; this.sample=sample;
    }
    public int getTestCaseId(){return testCaseId;} public int getProblemId(){return problemId;}
    public String getInput(){return input;} public String getExpectedOutput(){return expectedOutput;}
    public boolean isSample(){return sample;}
}
