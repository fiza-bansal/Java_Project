package util;
import java.util.Scanner;

public class InputHelper {
    private final Scanner scanner;
    public InputHelper(Scanner scanner){
    	this.scanner=scanner;
    	}
    public int readInt(String prompt){
        while(true){
        	System.out.print(prompt);
        	String s=scanner.nextLine().trim();
            try{
            	return Integer.parseInt(s);
            	}
            catch(NumberFormatException e){
            	System.out.println("Enter a valid integer.");
            	}
            }
    }
    public String readLine(String prompt){
    	System.out.print(prompt);
    	return scanner.nextLine().trim();
    	}
}

