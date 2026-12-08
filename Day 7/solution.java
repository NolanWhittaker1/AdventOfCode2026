import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class day7 {
    public static void main(String[] args) throws IOException {
        String fileName = args[0];
        List<String> lines = Files.readAllLines(Path.of(fileName));
        solveDay7(lines);
    }

    public static String solveDay7(List<String> input) {
        List<String[]> rules = new ArrayList<>();
        for (String line : input) {
            if (line == null || line.isBlank()) {
                continue;
            }
            rules.add(line.trim().split("\\s+"));
        }

        Map<String, Integer> index = new LinkedHashMap<>();
        for (String[] w : rules) {
            index.putIfAbsent(w[0], index.size());
            if (w[2].equals("between")) {
                index.putIfAbsent(w[3], index.size());
                index.putIfAbsent(w[5], index.size());
            } else if (w[3].equals("from")) {
                index.putIfAbsent(w[4], index.size());
            }
        }
        int n = index.size();

        double[][] m = new double[rules.size()][n + 2];
        for (int r = 0; r < rules.size(); r++) {
            String[] w = rules.get(r);
            int self = index.get(w[0]);
            if (w[2].equals("at")) {                       
                String[] c = w[3].split(",");
                m[r][self] = 1;
                m[r][n] = Integer.parseInt(c[0]);
                m[r][n + 1] = Integer.parseInt(c[1]);
            } else if (w[2].equals("between")) {          
                m[r][self] += 2;
                m[r][index.get(w[3])] -= 1;
                m[r][index.get(w[5])] -= 1;
            } else {                                       
                String[] c = w[2].split(",");
                m[r][self] += 1;
                m[r][index.get(w[4])] -= 1;
                m[r][n] = Integer.parseInt(c[0]);
                m[r][n + 1] = Integer.parseInt(c[1]);
            }
        }

        int[] pivotRowOfColumn = reduce(m, n);

        int[] part1 = locate("SHOVEL", index, m, pivotRowOfColumn, n);
        System.out.println(part1 == null ? "SHOVEL is not determined" : "Answer is " + part1[0] + "," + part1[1]);

        int[] part2 = locate("X", index, m, pivotRowOfColumn, n);
        System.out.println(part2 == null ? "X is not determined" : "Answer is " + part2[0] + "," + part2[1]);

        return "";
    }

    private static int[] reduce(double[][] m, int n) {
        int[] pivotRowOfColumn = new int[n];
        Arrays.fill(pivotRowOfColumn, -1);
        int row = 0;
        for (int col = 0; col < n && row < m.length; col++) {
            int best = row;
            for (int r = row + 1; r < m.length; r++) {
                if (Math.abs(m[r][col]) > Math.abs(m[best][col])) {
                    best = r;
                }
            }
            if (Math.abs(m[best][col]) < 1e-9) {
                continue;                                   
            }
            double[] tmp = m[row]; m[row] = m[best]; m[best] = tmp;

            double p = m[row][col];
            for (int c = col; c < n + 2; c++) {
                m[row][c] /= p;
            }
            for (int r = 0; r < m.length; r++) {
                if (r != row && Math.abs(m[r][col]) > 1e-12) {
                    double f = m[r][col];
                    for (int c = col; c < n + 2; c++) {
                        m[r][c] -= f * m[row][c];
                    }
                }
            }
            pivotRowOfColumn[col] = row;
            row++;
        }
        return pivotRowOfColumn;
    }

    private static int[] locate(String name, Map<String, Integer> index, double[][] m, int[] pivotRow, int n) {
        Integer col = index.get(name);
        if (col == null || pivotRow[col] < 0) {
            return null;
        }
        double[] row = m[pivotRow[col]];
        for (int c = 0; c < n; c++) {
            if (c != col && pivotRow[c] < 0 && Math.abs(row[c]) > 1e-9) {
                return null;
            }
        }
        return new int[]{(int) Math.round(row[n]), (int) Math.round(row[n + 1])};
    }
}