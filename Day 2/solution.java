import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day02 {
     private static final Map<Character, Integer> map = Map.of(
        'r', 0,
        'o', 1,
        'y', 2,
        'g', 3,
        'b', 4,
        'v', 5
    );

    public static void main(String[] args) throws IOException {
        String fileName = args[0];
        List<String> lines = Files.readAllLines(Path.of(fileName));
        ArrayList<Integer> input = new ArrayList<>();
        for(String line: lines) {
            solutionToDay2Part1(line);
            solutionToDay2Part2(line);
            System.out.println("");
        }
    }

    public static void solutionToDay2Part1(String input) {
        char current = 'r';
        int total = 0;
        for(int i = 0; i < input.length(); i++) {
            char target = input.charAt(i);
            int steps = target == current ? 6: (((map.get(target) - map.get(current)) % 6) + 6) % 6;
            total+=steps;
            current = target;
        }
        System.out.println(total);
        return;
    }

    public static void solutionToDay2Part2(String input) {
        HashMap<Character, Integer> hm = new HashMap<>();
        for(int i = 0; i < input.length(); i++) {
            hm.put(input.charAt(i), hm.getOrDefault(input.charAt(i), 0) + 1); 
        }
        char last = 'r';
        int total = 0;

        if(hm.getOrDefault('r', 0) != 0) {
            int num = hm.get('r');
            total+=(6*num);
            last = 'r';
        }
        
        if(hm.getOrDefault('v', 0) != 0) {
            int num = hm.get('v');
            total+=((6*(num - 1)) + (5));
            last = 'v';
        }
     
        if(hm.getOrDefault('b', 0) != 0) {
            int num = hm.get('b');
            int multiplier = (((map.get('b') - map.get(last)) % 6) + 6) % 6;
            total+=((6*(num - 1)) + (multiplier));
            last = 'b';
        }

        if(hm.getOrDefault('g', 0) != 0) {
            int num = hm.get('g');
            int multiplier = (((map.get('g') - map.get(last)) % 6) + 6) % 6;
            total+=((6*(num - 1)) + (multiplier));
            last = 'g';
        }

        if(hm.getOrDefault('y', 0) != 0) {
            int num = hm.get('y');
            int multiplier = (((map.get('y') - map.get(last)) % 6) + 6) % 6;
            total+=((6*(num - 1)) + (multiplier));
            last = 'y';
        }
        if(hm.getOrDefault('o', 0) != 0) {
            int num = hm.get('o');
            int multiplier = (((map.get('o') - map.get(last)) % 6) + 6) % 6;
            total+=((6*(num - 1)) + (multiplier));
            last = 'o';
        }
        System.out.println(total + " is total");

        return;
    
    }
}