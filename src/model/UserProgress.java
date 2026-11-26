package model;
public class UserProgress {
    private int userId,totalSolved,totalSubmissions,totalXp;
    
    public UserProgress(int userId,int solved,int submissions,int xp){
        this.userId=userId;
        this.totalSolved=solved;
        this.totalSubmissions=submissions;
        this.totalXp=xp;
    }
    public int getUserId(){
    	return userId;
    	} 
    public int getTotalSolved(){
    	return totalSolved;
    	}
    public int getTotalSubmissions(){
    	return totalSubmissions;
    	}
    public int getTotalXp(){
    	return totalXp;
    	}
    @Override public String toString(){
    	return "Solved: "+totalSolved+" | Submissions: "+totalSubmissions+" | XP: "+totalXp;
    	}
}
