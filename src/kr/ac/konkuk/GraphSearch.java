package kr.ac.konkuk;

import java.util.Queue;
import java.util.ArrayDeque;

public class GraphSearch {
    private int[][] Matrix;
    private int size;

    public GraphSearch(int[][] matrix){
        this.Matrix = matrix;
        this.size = matrix.length;
    }
    public void DFS() {
        boolean[] visited = new boolean[size];

        dfs_rec(0,visited);

        System.out.println();
    }

    private void dfs_rec(int current, boolean[] visited) {
        visited[current] = true;

        if (current != 0)
            System.out.print(" - ");
        System.out.print(current+1);

        for (int next = 0; next < size; next++){

            if (Matrix[current][next] == 1 && !visited[next]){
                dfs_rec(next,visited);
            }
        }
    }

    public void BFS() {
        boolean[] visited = new boolean[size];

        Queue<Integer> queue = new ArrayDeque<>();

        visited[0] = true;
        queue.offer(0);

        while (!queue.isEmpty()){

            int current = queue.poll();

            if (current != 0)
                System.out.print(" - ");
            System.out.print(current+1);
            for (int next = 0; next < size; next++){

                if (Matrix[current][next] == 1 && !visited[next]){
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
        System.out.println();
    }

    static void Search(AdjacencyMatrix input1) {
        System.out.println("1. 그래프 탐방 수행 결과");
        for(int i = 0; i < input1.getMatrices().size(); i++) {
            int[][] matrix = input1.getMatrices().get(i);
            GraphSearch gs = new GraphSearch(matrix);
            System.out.println("\n그래프 [" + (i + 1) + "]");
            System.out.println("----------------------------");
            System.out.println("깊이 우선 탐색");
            gs.DFS();
            System.out.println("너비 우선 탐색");
            gs.BFS();
            System.out.println("============================");
        }
    }
}
