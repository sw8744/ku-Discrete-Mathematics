package kr.ac.konkuk;

import java.util.Queue;
import java.util.ArrayDeque;
import java.util.List;

public class GraphSearch {
    private int[][] matrix;
    private int size;

    GraphSearch() {
    }

    public GraphSearch(int[][] matrix) {
        loadGraph(matrix);
    }

    private void loadGraph(int[][] matrix) {
        this.matrix = matrix;
        this.size = matrix.length;
    }

    public void dfs() {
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
            if (matrix[current][next] == 1 && !visited[next]){
                dfs_rec(next,visited);
            }
        }
    }

    public void bfs() {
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

                if (matrix[current][next] == 1 && !visited[next]){
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
        System.out.println();
    }

    void search(AdjacencyMatrix input1) {
        System.out.println("1. 그래프 탐방 수행 결과");
        List<int[][]> graphs = input1.getMatrices();
        for (int i = 0; i < graphs.size(); i++) {
            loadGraph(graphs.get(i));
            printSearchResults(i + 1);
        }
    }

    private void printSearchResults(int graphNo) {
        System.out.println("\n그래프 [" + graphNo + "]");
        System.out.println("----------------------------");
        System.out.println("깊이 우선 탐색");
        dfs();
        System.out.println("너비 우선 탐색");
        bfs();
        System.out.println("============================");
    }
}
