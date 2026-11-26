package util;
import model.Difficulty;
public final class ValidationUtil {
    private ValidationUtil(){}
    
    public static boolean validEmail(String s){
    	return s!=null && s.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    	}
    public static boolean validUsername(String s){
    	return s!=null && s.matches("[A-Za-z0-9_]{3,20}");
    	}
    public static boolean validDifficulty(String s){
    	return Difficulty.isValid(s);
    	}
}
