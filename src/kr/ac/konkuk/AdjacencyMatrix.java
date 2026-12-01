package kr.ac.konkuk;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AdjacencyMatrix {
    private List<int[][]> matrices = new ArrayList<>();
    private int index = 0;

    AdjacencyMatrix(String path, boolean hasWeight) {
        File file = new File(path);
        try {
            Scanner scan = new Scanner(file);

            while(scan.hasNext()) {
                int size = Integer.parseInt(scan.nextLine().strip());
                int[][] matrix = new int[size][size];
                for(int i = 0; i < size; i++) {
                    String line = scan.nextLine();
                    String[] info = line.strip().split(" ");
                    int target = Integer.parseInt(info[0]);
                    int node;
                    int weight;
                    for(int j = 1; j < info.length; j++) {
                        if(hasWeight) {
                            node = Integer.parseInt(info[j]);
                            weight = Integer.parseInt(info[++j]);
                        }
                        else {
                            node = Integer.parseInt(info[j]);
                            weight = 1;
                        }
                        matrix[target - 1][node - 1] = weight;
                    }
                }
                this.matrices.add(matrix);
                index++;
            }

        } catch (FileNotFoundException e) {
            System.out.println("파일이 존재하지 않음");
            throw new RuntimeException(e);
        }
    }

    public List<int[][]> getMatrices() {
        return matrices;
    }

    @Override
    public String toString() {
        String str = "";
        for(int i = 0; i < this.index; i++) {
            str += "<" + i + ">" + "\n";
            for(int j = 0; j < matrices.get(i).length; j++) {
                for(int k = 0; k < matrices.get(i)[j].length; k++) {
                    str += matrices.get(i)[j][k] + " ";
                }
                str += "\n";
            }
            str += "\n";
        }
        return str;
    }
}
