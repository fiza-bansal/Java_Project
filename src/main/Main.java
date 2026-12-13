
package main;

import model.*;
import service.*;
import util.*;
import java.util.*;

public class Main {

    private static final Scanner SC = new Scanner(System.in);
    private static final InputHelper IN = new InputHelper(SC);

    private static final AuthService AUTH = new AuthService();
    private static final UserService USERS = new UserService();
    private static final ProblemService PROBLEMS = new ProblemService();
    private static final SubmissionService SUBMISSIONS = new SubmissionService();
    private static final ProgressService PROGRESS = new ProgressService();
    private static final LeaderboardService LEADERBOARD = new LeaderboardService();

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       ALGO ARENA - CODE PRACTICE");
        System.out.println("====================================");

        while (true) {

            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("0. Exit");

            int choice = IN.readInt("Choose: ");

            try {

                if (choice == 0) {
                    System.out.println("Goodbye!");
                    break;
                }

                else if (choice == 1) {
                    register();
                }

                else if (choice == 2) {
                    User user = login();

                    if (user != null) {
                        dashboard(user);
                    }
                }

                else {
                    System.out.println("Invalid choice.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void register() throws Exception {

        String name = IN.readLine("Username: ");
        String email = IN.readLine("Email: ");
        String password = IN.readLine("Password: ");

        User user = AUTH.register(name, email, password);

        System.out.println("Account created. Your user ID: " + user.getUserId());
    }

    private static User login() throws Exception {

        String email = IN.readLine("Email: ");
        String password = IN.readLine("Password: ");

        User user = AUTH.login(email, password);

        System.out.println("Welcome, " + user.getUsername());

        return user;
    }

    private static void dashboard(User user) throws Exception {

        boolean active = true;

        while (active) {

            System.out.println("\n" + user.getDashboardLabel());

            System.out.println("1. Browse problems");
            System.out.println("2. Search/filter problems");
            System.out.println("3. View problem");
            System.out.println("4. Submit Java solution");
            System.out.println("5. My progress");
            System.out.println("6. Submission history");
            System.out.println("7. Leaderboard");
            System.out.println("8. Profile");
            System.out.println("0. Logout");

            int choice = IN.readInt("Choose: ");

            if (choice == 1) {
                PROBLEMS.all().forEach(System.out::println);
            }

            else if (choice == 2) {

                String keyword = IN.readLine("Title keyword: ");
                String difficulty = IN.readLine("Difficulty ALL/EASY/MEDIUM/HARD: ");
                difficulty = difficulty.toUpperCase();

                PROBLEMS.search(keyword, difficulty).forEach(System.out::println);
            }

            else if (choice == 3) {
                viewProblem();
            }

            else if (choice == 4) {
                submit(user);
            }

            else if (choice == 5) {
                System.out.println(PROGRESS.getProgress(user.getUserId()));
            }

            else if (choice == 6) {

                List<Submission> history =
                        PROGRESS.history(user.getUserId());

                if (history.isEmpty()) {
                    System.out.println("No submissions found.");
                }

                else {

                    System.out.println("\n========== SUBMISSION HISTORY ==========");

                    for (Submission s : history) {

                        Optional<Problem> problem =
                                PROBLEMS.get(s.getProblemId());

                        String title = problem.isPresent()
                                ? problem.get().getTitle()
                                : "Unknown problem";

                        System.out.println("----------------------------------------");
                        System.out.println("Submission ID: " + s.getSubmissionId());
                        System.out.println("Problem: " + title);
                        System.out.println("Language: " + s.getLanguage());
                        System.out.println("Status: " + s.getStatus());
                        System.out.println("Submitted at: " + s.getSubmittedAt());
                    }

                    System.out.println("----------------------------------------");
                }
            }

            else if (choice == 7) {

                System.out.println("RANK  USER                 XP       SOLVED");

                LEADERBOARD.top(10).forEach(System.out::println);
            }

            else if (choice == 8) {

                User fresh = USERS.getProfile(user.getUserId());

                if (fresh == null) {
                    System.out.println("Profile unavailable");
                } else {
                    System.out.println(fresh.getDashboardLabel() + " | " + fresh.getEmail());
                }
            }

            else if (choice == 0) {
                active = false;
            }

            else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void viewProblem() throws Exception {

        int id = IN.readInt("Problem ID: ");

        Optional<Problem> problem = PROBLEMS.get(id);

        if (problem.isEmpty()) {
            System.out.println("Problem not found.");
            return;
        }

        Problem p = problem.get();

        System.out.println("\n" + p.getTitle() + " [" + p.getDifficulty() + "]");
        System.out.println(p.getDescription());
        System.out.println("Sample input:\n" + p.getSampleInput());
        System.out.println("Sample output:\n" + p.getSampleOutput());
    }

    private static void submit(User user) throws Exception {

        int id = IN.readInt("Problem ID: ");

        // Check whether the problem exists.
        Optional<Problem> problem = PROBLEMS.get(id);

        if (problem.isEmpty()) {
            System.out.println("Problem not found.");
            return;
        }

        System.out.println("Paste Java source code.");
        System.out.println("Type END on a new line to finish.");

        StringBuilder code = new StringBuilder();

        while (true) {

            String line = SC.nextLine();

            if (line.equals("END")) {
                break;
            }

            code.append(line).append("\n");
        }

        String result = SUBMISSIONS.submit(
            user.getUserId(),
            id,
            code.toString()
        );

        System.out.println(result);

        // Ask the user whether they consider the problem solved.
        String answer = IN.readLine(
            "Have you successfully solved this problem? (yes/no): "
        );

        if (answer.equalsIgnoreCase("yes")
                || answer.equalsIgnoreCase("y")) {

            boolean awarded = PROGRESS.markSolved(
                user.getUserId(),
                id
            );

            if (awarded) {
                System.out.println("Problem marked as solved!");
                System.out.println("XP awarded: " + problem.get().getXp());
            }

            else {
                System.out.println("You have already received XP for this problem.");
            }
        }

        else {
            System.out.println("Submission saved. No XP awarded.");
        }
    }
}
