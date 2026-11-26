package model;

public final class SubmissionStatus {

    private SubmissionStatus() {}

    public static final String SUBMITTED = "SUBMITTED";

    public static final String ACCEPTED = "ACCEPTED";
    public static final String WRONG_ANSWER = "WRONG_ANSWER";
    public static final String COMPILATION_ERROR = "COMPILATION_ERROR";
    public static final String RUNTIME_ERROR = "RUNTIME_ERROR";
    public static final String TIME_LIMIT_EXCEEDED = "TIME_LIMIT_EXCEEDED";
}
