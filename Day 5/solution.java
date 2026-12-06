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
        String[] input = lines.get(0).split(" ");
        solutionToDay4(input);
        testCases();
    }

    public static void solutionToDay4(String[] commands) {
        int sum = 0;
        HashMap<Integer, Integer> hm = new HashMap<>();
        
        for(int i = 0; i < commands.length; i++) {
            for(int j = 0; j < commands.length; j++) {
                for(int k = 0; k < commands.length; k++) {
                    List<String> temp = new ArrayList<>();
                    temp.add(commands[i]);
                    temp.add(commands[j]);
                    temp.add(commands[k]);
                    hm.put(performCalculation(temp), 1);
                }
            }
        }

        for(Map.Entry<Integer, Integer> entry: hm.entrySet()) {
            sum+=entry.getKey();
        }
        System.out.println("Part 1: " + sum);

        System.out.println("Part 2: " + performCalculation2(commands));

        return;
    }

     public static Integer performCalculation(List<String> commands) {
        int total = 0;
        String curr = "0";
        for(int i = 0; i < 3; i++) {
            String command = commands.get(i);
            curr = performCommand(command, curr);
        }
        if(curr != "") {
            total = Integer.parseInt(curr);
        } else {
            total = 0;
        }
        return total;
    }

    public static Integer performCalculation2(String[] commands) {
        int total = 0;
        String curr = "0";
        HashMap<Integer, Integer> seen = new HashMap<>();
        performCalcs(curr, seen, commands);
        
        for(Map.Entry<Integer, Integer> entry : seen.entrySet()) {
            total+=entry.getKey();
        }
        return total;
    }
    
    public static String performCommand(String command, String curr) {
        if(command.charAt(1) == '*') {
                curr = multiplication(curr, command.charAt(2));
            } else if(command.charAt(1) == '/') {
                curr = divide(curr, command.charAt(2));
            } else if(command.charAt(1) == 'o') {
                curr = oct(curr);
            } else if(command.charAt(1) == 'b') {
                curr = backspce(curr);
            } else if(command.charAt(2) == '-') {
                curr = replace(curr, command.charAt(1), command.charAt(4));
            } else {
                curr = append(curr, command.charAt(1));
            }
        return curr;
    }

    public static void performCalcs(String str, HashMap<Integer, Integer> seen, String[] commands) {
        if(str == "" || str == "-") {
            return;
        }
        int value = Integer.parseInt(str);
        if ((value <= 9999 && value >= 0) && seen.getOrDefault(value, 0) == 0) {
            seen.put(value, 1);
            for (String command : commands) {
                String newStr = performCommand(command, str);
                performCalcs(newStr, seen, commands);
            }
        }
    }

    public static String append(String str, Character c) {
        return str + c;
    }

    public static String multiplication(String str, Character c) {
        if(str == "") {
            return "";
        }
        int num = Integer.parseInt(str) * (c - '0');
        return String.valueOf(num);
    }

    public static String divide(String str, Character c) {
        if(str == "") {
            return "";
        }
        int num = Integer.parseInt(str) / (c - '0');
        return String.valueOf(num);
    }

     public static String replace(String str, Character c, Character c1) {
        String newStr = "";
        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == c) {
                newStr+=c1;
            } else {
                newStr+=str.charAt(i);
            }
        }
        return newStr;
    }

    public static String oct(String str) {
        if (str == null || str.isBlank()) {
            return "";
        }
        int decimalValue = Integer.parseInt(str.trim());
        return Integer.toOctalString(decimalValue);
    }

    public static String backspce(String str) {
        if(str.length() == 0) {
            return "";
        }
        return str.substring(0, str.length() - 1);
    } 

    public static void testCases() {
        //System.out.println("#1 " + (append("", 'c')));
        //System.out.println("#2 " + (append("abcd", 'e')));
        //System.out.println("#3 " + (multiplication("", '5')));
        //System.out.println("#4 " + (multiplication("7", '5')));
        //System.out.println("#5 " + (divide("60", '5')));
        //System.out.println("#6 " + (divide("", '5')));
        //System.out.println("#7 " + (replace("0334", '3','9')));
        //System.out.println("#8 " + (oct("123")));
    }

}