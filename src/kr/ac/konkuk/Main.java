package kr.ac.konkuk;

public class Main {
    public static void main(String[] args) {
        AdjacencyMatrix input1 = new AdjacencyMatrix("input1.txt", false);
        AdjacencyMatrix input2 = new AdjacencyMatrix("input2.txt", true);

        new GraphSearch().search(input1);

        System.out.println();

        new ShortestPath().allShortestPath(input2);
    }
}
