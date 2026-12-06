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
        String longLine = "";
        for(String line : lines) {
            longLine+=line;
        }
        List<String> newLines = new ArrayList<>();
        newLines.add(longLine);
        solutionToDay4(newLines);
    }
    // red (r), orange (o), yellow (y), green (g), blue (b), and violet (v).

    private static final Map<Character, Integer> map = Map.of(
        'r', 0,
        'o', 1,
        'y', 2,
        'g', 3,
        'b', 4,
        'v', 5
    );

    public static void solutionToDay4(List<String> lines) {
        int res = 0;
        for(String line: lines) {
            //System.out.println(line);
            int score = 0;
            boolean broken = false;
            for(int i = 1; i < line.length(); i++) {
                //System.out.println("Trying size: " + i);
                char[] temp = new char[i];
                broken = false;
                for(int j = 0; j < line.length(); j++) {
                    char character = line.charAt(j);
                    int index = j % temp.length;
                    if(!map.containsKey(temp[index]) && character != '?'){
                        temp[index] = character;
                    } else if((map.containsKey(temp[index]) && character != temp[index]) && character != '?') {
                        //System.out.println("Broken at index " + index + " showing: " + temp[index] + " != " + character);
                        broken = true;
                        break;
                    }
                    //showArray(temp);
                }
                if(!broken) {
                    //System.out.println("done + found: " + temp.toString());
                    score = temp.length;
                    break;
                }
                //System.out.println("");
            }
            if(broken) {
                score = line.length();
            }
            res+=score;
            //System.out.println("Line: " + line + " score:" + score);
            
        }
        System.out.println("Answer: " + res);
        return;

    }

    public static void showArray(char[] arr) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
    }
}