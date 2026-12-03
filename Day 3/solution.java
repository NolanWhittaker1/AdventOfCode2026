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
        char[][] arr = new char[lines.size()][lines.get(0).length()];
        for(int j = 0; j < lines.size(); j++) {
            for(int i = 0; i < lines.get(j).length(); i++) {
                arr[j][i] = lines.get(j).charAt(i);
            }
        }
        solutionToDay3(arr);
        solutionToDay3Part2(arr);
    }
    public static void solutionToDay3(char[][] arr) {
        int res = 0;
        
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr.length; j++) {
                if(arr[i][j] == '#') {
                    res+=countSquares(i, j, arr);
                }
            }
        }

        System.out.println("There are " + res + " squares");
        return;

    }

    public static int countSquares(int i, int j, char[][] c) {
        int temp = 0;
        int var = 1;
        //System.out.println("Inside: " + i + " " + j);
        while(i + var < c.length && j + var < c.length) {
            if(c[i+var][j+var] == '#' && c[i+var][j] == '#' && c[i][j+var] == '#') {
                temp++;
            }
            //System.out.println("Checking down: " + (i+var) + "," + j + " right: " + i + "," + (j+var) + " horizontal: " + (j+var) + "," + (i+var));
            var++;
        }
        return temp;
    }

    public static void solutionToDay3Part2(char[][] arr) {
        List<int[]> trees = new ArrayList<>();
        int res = 0;
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr.length; j++) {
                if(arr[i][j] == '#') {
                    int[] temp  = {i, j};
                    trees.add(temp);
                    //System.out.println("Added tree: " + temp[0] + ", " + temp[1]);
                }
            }
        }

        for(int i = 0; i < trees.size(); i++) {
            for(int j = i + 1; j < trees.size(); j++) {
                int[] tree1 = trees.get(i);
                int[] tree2 = trees.get(j);
                int a = tree2[0] - tree1[0];
                int b =  tree2[1] - tree1[1];
                int[] x3 = {tree2[0] + b, tree2[1] - a};
                int[] x4 = {tree1[0] + b, tree1[1] - a};
                if((x3[0] >= arr.length || x3[0] < 0) || (x3[1] >= arr.length || x3[1] < 0)  || ((x4[0] >= arr.length || x4[0] < 0) ) || (x4[1] >= arr.length || x4[1] < 0)) {
                    continue;
                }
                if(arr[x3[0]][x3[1]] == '#' && arr[x4[0]][x4[1]] == '#') {
                    res++;
                }
                //System.out.println(tree1[0] + "," + tree1[1] + "    |   " + tree2[0] + "," + tree2[1] + "   |   " +  x3[0] + "," + x3[1] + "    |   " + x4[0] + "," + x4[1]);
            }
        }

        System.out.println("There are " + res / 2 + " rotated squares.");

    }
}