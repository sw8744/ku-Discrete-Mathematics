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
}
