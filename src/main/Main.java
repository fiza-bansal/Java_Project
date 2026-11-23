package main;
import dao.*;
import exception.*;
import model.*;
import service.*;
import util.*;
import java.util.*;
import java.nio.file.*;
public class Main {
    private static final Scanner SC=new Scanner(System.in);
    private static final InputHelper IN=new InputHelper(SC);
    private static final AuthService AUTH=new AuthService();
    private static final UserService USERS=new UserService();
    private static final ProblemService PROBLEMS=new ProblemService();
    private static final SubmissionService SUBMISSIONS=new SubmissionService();
    private static final ProgressService PROGRESS=new ProgressService();
    private static final LeaderboardService LEADERBOARD=new LeaderboardService();
    public static void main(String[] args){
        System.out.println("====================================");
        System.out.println("       ALGO ARENA - CODE PRACTICE    ");
        System.out.println("====================================");
        while(true){
            System.out.println("\n1. Register\n2. Login\n0. Exit");
            int choice=IN.readInt("Choose: ");
            try{
                if(choice==0){System.out.println("Goodbye!");break;}
                if(choice==1)register();
                else if(choice==2){User u=login();if(u!=null)dashboard(u);}
                else System.out.println("Invalid choice.");
            }catch(Exception e){System.out.println("Error: "+e.getMessage());}
        }
    }
    private static void register()throws Exception{
        String name=IN.readLine("Username: ");String email=IN.readLine("Email: ");
        String pass=IN.readLine("Password: ");
        User u=AUTH.register(name,email,pass);System.out.println("Account created. Your user ID: "+u.getUserId());
    }
    private static User login()throws Exception{
        String email=IN.readLine("Email: ");String pass=IN.readLine("Password: ");
        User u=AUTH.login(email,pass);System.out.println("Welcome, "+u.getUsername());return u;
    }
    private static void dashboard(User user)throws Exception{
        boolean active=true;
        while(active){
            System.out.println("\n"+user.getDashboardLabel());
            System.out.println("1. Browse problems\n2. Search/filter problems\n3. View problem\n4. Submit Java solution");
            System.out.println("5. My progress\n6. Submission history\n7. Leaderboard\n8. Profile\n0. Logout");
            int ch=IN.readInt("Choose: ");
            switch(ch){
                case 1 -> PROBLEMS.all().forEach(System.out::println);
                case 2 -> {String key=IN.readLine("Title keyword (blank for all): ");String diff=IN.readLine("Difficulty ALL/EASY/MEDIUM/HARD: ").toUpperCase();PROBLEMS.search(key,diff).forEach(System.out::println);}
                case 3 -> viewProblem();
                case 4 -> submit(user);
                case 5 -> System.out.println(PROGRESS.getProgress(user.getUserId()));
                case 6 -> PROGRESS.history(user.getUserId()).forEach(s->System.out.println("#"+s.getSubmissionId()+" Problem "+s.getProblemId()+" "+s.getStatus()+" "+s.getSubmittedAt()));
                case 7 -> {System.out.println("RANK  USER                 XP       SOLVED");LEADERBOARD.top(10).forEach(System.out::println);}
                case 8 -> {User fresh=USERS.getProfile(user.getUserId());System.out.println(fresh==null?"Profile unavailable":fresh.getDashboardLabel()+" | "+fresh.getEmail());}
                case 0 -> active=false;
                default -> System.out.println("Invalid choice.");
            }
        }
    }
    private static void viewProblem()throws Exception{
        int id=IN.readInt("Problem ID: ");Optional<Problem> p=PROBLEMS.get(id);
        if(p.isEmpty()){System.out.println("Problem not found.");return;}
        Problem x=p.get();System.out.println("\n"+x.getTitle()+" ["+x.getDifficulty()+"]");
        System.out.println(x.getDescription());System.out.println("Sample input:\n"+x.getSampleInput());
        System.out.println("Sample output:\n"+x.getSampleOutput());
    }
    private static void submit(User user)throws Exception{
        int id=IN.readInt("Problem ID: ");System.out.println("Paste Java source code. Finish input with a line containing END");
        StringBuilder code=new StringBuilder();
        while(true){String line=SC.nextLine();if("END".equals(line))break;code.append(line).append(System.lineSeparator());}
        System.out.println(SUBMISSIONS.submit(user.getUserId(),id,code.toString()));
    }
}
