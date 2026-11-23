package service;
import model.TestCase;
import model.SubmissionStatus;
import util.JavaFileManager;
import util.OutputComparator;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CompletableFuture;
public class CodeRunner {
    private final JavaFileManager files=new JavaFileManager();
    public Result execute(String source,List<TestCase> tests)throws Exception{
        Path dir=files.createWorkspace(source);
        try{
            Process compile=new ProcessBuilder("javac","Main.java").directory(dir.toFile()).redirectErrorStream(true).start();
            CompletableFuture<String> compileOutput=CompletableFuture.supplyAsync(() -> readQuietly(compile.getInputStream()));
            if(!compile.waitFor(10,TimeUnit.SECONDS)){compile.destroyForcibly();return new Result(SubmissionStatus.COMPILATION_ERROR,"Compilation timed out.");}
            String compileOut=compileOutput.get(2,TimeUnit.SECONDS);
            if(compile.exitValue()!=0)return new Result(SubmissionStatus.COMPILATION_ERROR,compileOut);
            for(TestCase tc:tests){
                Process run=new ProcessBuilder("java","Main").directory(dir.toFile()).redirectErrorStream(true).start();
                try(BufferedWriter w=new BufferedWriter(new OutputStreamWriter(run.getOutputStream()))){w.write(tc.getInput());}
                CompletableFuture<String> outputFuture=CompletableFuture.supplyAsync(() -> readQuietly(run.getInputStream()));
                if(!run.waitFor(3,TimeUnit.SECONDS)){run.destroyForcibly();return new Result(SubmissionStatus.TIME_LIMIT_EXCEEDED,"Execution exceeded 3 seconds.");}
                String output=outputFuture.get(2,TimeUnit.SECONDS);
                if(run.exitValue()!=0)return new Result(SubmissionStatus.RUNTIME_ERROR,output);
                if(!OutputComparator.matches(tc.getExpectedOutput(),output))return new Result(SubmissionStatus.WRONG_ANSWER,"Expected: "+tc.getExpectedOutput()+" | Actual: "+output);
            }
            return new Result(SubmissionStatus.ACCEPTED,"All test cases passed.");
        } finally {files.deleteWorkspace(dir);}
    }
    private String readQuietly(InputStream in){
        try{return new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);}
        catch(IOException e){return "Unable to read process output: "+e.getMessage();}
    }
    public static class Result {
        private final String status,details;
        public Result(String s,String d){status=s;details=d;}
        public String getStatus(){return status;} public String getDetails(){return details;}
    }
}
