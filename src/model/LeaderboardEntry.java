package model;

public class LeaderboardEntry implements Comparable<LeaderboardEntry> {
    private int rank,userId,xp,solved;
    private String username;
    
    public LeaderboardEntry(int rank,int userId,String username,int xp,int solved){
        this.rank=rank;
        this.userId=userId;
        this.username=username;
        this.xp=xp;
        this.solved=solved;
    }
    
    public int getRank(){
    	return rank;
    	} 
    public int getUserId(){
    	return userId;
    	}
    
    public String getUsername(){
    	return username;
    	}
    public int getXp(){
    	return xp;
    	} 
    public int getSolved(){
    	return solved;
    	}
    
    @Override public int compareTo(LeaderboardEntry e){
    	return Integer.compare(e.xp,xp);
    	}
    
    @Override public String toString(){
    	return String.format("%-5d %-20s %-8d %d",rank,username,xp,solved);
    	}
}
