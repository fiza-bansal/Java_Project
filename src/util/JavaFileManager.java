package util;
import java.io.IOException;
import java.nio.file.*;
public class JavaFileManager {
    public Path createWorkspace(String source) throws IOException {
        Path dir=Files.createTempDirectory("algoarena-");
        Files.writeString(dir.resolve("Main.java"),source);
        return dir;
    }
    public void deleteWorkspace(Path dir) {
        if(dir==null)return;
        try(var walk=Files.walk(dir)){walk.sorted(java.util.Comparator.reverseOrder()).forEach(p->{try{Files.deleteIfExists(p);}catch(IOException ignored){}});}
        catch(IOException ignored){}
    }
}
