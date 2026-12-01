package kr.ac.konkuk;

import java.util.List;

public class ShortestPath {

    static final int MAX_VERTEX = 100;
    static final long INF = Long.MAX_VALUE / 4;
    static final int NONE = -1;
    static final String SEP = " - ";


    static int[][] GraphMatrix_2;


    static int LoadGraph2(int[][] matrix) {
        GraphMatrix_2 = matrix;
        return matrix.length;
    }

    // dijkstra 알고리즘
    static void DM_SP(int n, int start, long[] dist, int[] prev) {

        boolean[] visited = new boolean[n];

        // 초기화
        for (int i = 0; i < n; i++) {
            dist[i] = INF;
            prev[i] = NONE;
            visited[i] = false;
        }
        dist[start] = 0;

        // 최단 거리와 경로 계산
        for (int k = 0; k < n; k++) {

        	
            int u = NONE;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && (u == NONE || dist[i] < dist[u]))
                    u = i;
            }
            if (u == NONE || dist[u] == INF) break;
            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (GraphMatrix_2[u][v] > 0 && !visited[v]) {
                    if (dist[u] + GraphMatrix_2[u][v] < dist[v]) {
                        dist[v] = dist[u] + GraphMatrix_2[u][v];
                        prev[v] = u;
                    }
                }
            }
        }
    }

    // 경로를 스택에 저장하고, 스택에서 꺼내 경로 출력
    static String PathBuilding(int target, int[] prev) {
        int[] stack = new int[prev.length];
        int top = 0, cur = target;

        while (cur != NONE) {
            stack[top++] = cur;
            cur = prev[cur];
        }
        StringBuilder sb = new StringBuilder();
        for (int i = top - 1; i >= 0; i--) {
            sb.append(stack[i] + 1);
            if (i > 0) sb.append(SEP);
        }
        return sb.toString();
    }

    // 그래프 하나의 결과 출력
    static void PrintShortestPaths(int graphNo, int n, int start, long[] dist, int[] prev) {
        System.out.println();
        System.out.println("그래프 [" + graphNo + "]");
        System.out.println("---------------------------");
        System.out.println("시작점: " + (start + 1));

        for (int v = 0; v < n; v++) {
            if (v == start) continue;
            if (dist[v] == INF) {
                System.out.println("정점 [" + (v + 1) + "]: 경로 없음");
            } else {
                System.out.println("정점 [" + (v + 1) + "]: " + PathBuilding(v, prev)
                                   + ", 길이: " + dist[v]);
            }
        }
        System.out.println("=========================");
    }

    // 전체 실행
    static void AllShortestPath(AdjacencyMatrix input2) {
        System.out.println("2. 최단 경로 구하기 수행 결과");

        long[] dist = new long[MAX_VERTEX];
        int[] prev = new int[MAX_VERTEX];

        List<int[][]> graphs = input2.getMatrices();
        for (int g = 0; g < graphs.size(); g++) {
            int n = LoadGraph2(graphs.get(g));
            if (n < 1 || n > MAX_VERTEX) {
                System.out.println("그래프 [" + (g + 1) + "] 정점 개수 오류: " + n);
                continue;
            }
            DM_SP(n, 0, dist, prev);
            PrintShortestPaths(g + 1, n, 0, dist, prev);
        }
    }
}
