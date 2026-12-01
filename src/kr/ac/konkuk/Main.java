package kr.ac.konkuk;

public class Main {
    static void main() {
        AdjacencyMatrix input1 = new AdjacencyMatrix("input1.txt", false);
        AdjacencyMatrix input2 = new AdjacencyMatrix("input2.txt", true);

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

        System.out.println();

        System.out.println("2. 최단 경로 구하기 수행 결과");
        for(int i = 0; i < input2.getMatrices().size(); i++) {
            int[][] matrix = input2.getMatrices().get(i);
            System.out.println("\n그래프 [" + (i + 1) + "]");
            System.out.println("----------------------------");
            // TODO: 최단 거리 알고리즘 코드 들어오면 추가 예정
            System.out.println("============================");
        }

    }
}
