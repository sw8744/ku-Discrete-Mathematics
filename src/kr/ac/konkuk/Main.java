package kr.ac.konkuk;

public class Main {
    static void main() {
        AdjacencyMatrix input1 = new AdjacencyMatrix("input1.txt", false);
        AdjacencyMatrix input2 = new AdjacencyMatrix("input2.txt", true);

        GraphSearch.Search(input1);

        System.out.println();

        ShortestPath.AllShortestPath(input2);
        }

}
