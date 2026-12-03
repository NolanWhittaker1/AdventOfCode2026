import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class Day01 {
    public static void main(String[] args) throws IOException {
        String fileName = args[0];
        List<String> lines = Files.readAllLines(Path.of(fileName));
        ArrayList<Integer> input = new ArrayList<>();
        for(String line: lines) {
            input.add(Integer.parseInt(line));
        }
        solutionToDay1(input);
    }
    public static void solutionToDay1(ArrayList<Integer> input) {
        Map<Integer, Integer> hm = new HashMap<>();
        Map<Integer, ArrayList<Integer>> buckets = new HashMap<>();

        for(int num : input) {
            hm.put(num, hm.getOrDefault(num, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : hm.entrySet()) {
            int freq = entry.getValue();
            if(buckets.getOrDefault(freq, null) == null) {
                buckets.put(freq, new ArrayList<>());
            }
            ArrayList<Integer> temp = buckets.get(freq);
            temp.add(entry.getKey());
            buckets.put(freq, temp);
        }

        List<Integer> top3 = new ArrayList<>();

        for (int i = input.size(); i >= 1 && top3.size() < 3; i--) {
            List<Integer> nums = buckets.get(i);
            if (nums != null) {
                for (int num : nums) {
                    top3.add(num);
                    if (top3.size() == 3) {
                        break;
                    }
                }
            }
        }

        List<Integer> bottom3 = new ArrayList<>();

        for (int i = 1; i < input.size() && bottom3.size() < 3; i++) {
            List<Integer> nums = buckets.get(i);
            if (nums != null) {
                for (int num : nums) {
                    bottom3.add(num);
                    if (bottom3.size() == 3) {
                        break;
                    }
                }
            }
        }

        int res1 = 1;
        int res2 = 1;

        for(int i = 0; i < 3; i++) {
            res1 = res1 * top3.get(i);
            res2 = res2 * bottom3.get(i);
        }
        
        System.out.println("Top 3: " + res1 + " bottom 3: " + res2);
        return;

    }
}