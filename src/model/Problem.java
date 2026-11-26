package model;

public class Problem implements Comparable<Problem> {
    private int problemId;
    private String title, description, difficulty, sampleInput, sampleOutput;
    private int xp;
    
    public Problem(int id,String title,String description,String difficulty,String in,String out,int xp){
        this.problemId=id; 
        this.title=title; 
        this.description=description;
        this.difficulty=difficulty; 
        this.sampleInput=in; 
        this.sampleOutput=out; 
        this.xp=xp;
    }
    
    public int getProblemId(){
    	return problemId;
    	}
    public String getTitle(){
    	return title;
    	}
    public String getDescription(){
    	return description;
    	}
    public String getDifficulty(){
    	return difficulty;
    	}
    public String getSampleInput(){
    	return sampleInput;
    	} 
    public String getSampleOutput(){
    	return sampleOutput;
    	}
    public int getXp(){
    	return xp;
    	}
    @Override public int compareTo(Problem p){
    	return Integer.compare(problemId,p.problemId);
    	}
    @Override public String toString(){
    	return String.format("%-5d %-30s %-8s %d XP",problemId,title,difficulty,xp);
    	}
}
