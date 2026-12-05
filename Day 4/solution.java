import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class Day04 {
    public static void main(String[] args) throws IOException {
        String fileName = args[0];
        List<String> lines = Files.readAllLines(Path.of(fileName));
        solutionToDay4(lines);
    }
    public static void solutionToDay4(List<String> lines) {
        for(String line: lines) {
            System.out.println(line);
            String[] rem = line.split("rgb");
            for(int i = 0; i < rem.length; i++) {
                System.out.println(rem[i]);
            }
            System.out.println("---");
        }
        return;

    }
}