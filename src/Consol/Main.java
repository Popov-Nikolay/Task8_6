package Consol;

import java.util.ArrayList;
import java.util.*;
import java.io.*;


public class Main {
    public static boolean isRectangular(int[][] m) {
        if (m == null || m.length == 0) return true;
        int w = m[0].length;
        for (int[] row : m) {
            if (row == null || row.length != w) return false;
        }
        return true;
    }

    public static int[][] readMatrix(String fileName) throws IOException {
        List<int[]> rows = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;               // пустые строки пропускаем
            String[] parts = line.split("\\s+");        // делим по пробелам
            int[] row = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                row[i] = Integer.parseInt(parts[i]);    // строка → число
            }
            rows.add(row);
        }
        int[][] m = rows.toArray(new int[0][]);             // список → массив
        if (!isRectangular(m)) {
            throw new IOException("Файл содержит не прямоугольную матрицу");
        }
        return m;
    }

    public static boolean isDuplicateColumns(int[][] m, int i, int j) {
        for (int k = 0; k < m.length; k++) {
            if (m[k][j] != m[k][i]) {
                return false;
            }
        }
        return true;
    }

    public static int[][] removeDuplicateColumns(int[][] m) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < m[0].length; i++) {
            for (int j = i + 1; j < m[0].length; j++) {
                if (isDuplicateColumns(m, i, j)) {
                    list.add(j);
                }
            }
        }
        ArrayList<ArrayList<Integer>> l1 = new ArrayList<>();
        for (int i = 0; i < m.length; i++) {
            l1.add(new ArrayList<>());
        }
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (!list.contains(j)) {
                    l1.get(i).add(m[i][j]);
                }
            }
        }
        int[][] m1 = new int[l1.size()][l1.get(0).size()];
        for (int i = 0; i < l1.size(); i++) {
            for (int j = 0; j < l1.get(0).size(); j++) {
                m1[i][j] = l1.get(i).get(j);
            }
        }
        return m1;
    }

    public static void writeElements(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println("");
        }
    }

    public static void writeMatrix(String fileName, int[][] m) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (int[] row : m) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < row.length; i++) {
                    if (i > 0) sb.append(' ');
                    sb.append(row[i]);
                }
                pw.println(sb);
            }
        }
    }
//    public static void main(String[] args) throws IOException {
//        String text = "src/text.txt";
//        int[][] m = readMatrix(text);
//        int[][] m1 = removeDuplicateColumns(m);
//        writeMatrix(text, m1);
//        writeElements(m);
//        System.out.println("");
//        writeElements(m1);
//    }
}