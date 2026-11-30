package kr.ac.konkuk;

public class Main {
    static void main() {
        System.out.println("Hello, World!");
        AdjacencyMatrix input1 = new AdjacencyMatrix("input1.txt", false);
        AdjacencyMatrix input2 = new AdjacencyMatrix("input2.txt", true);
        System.out.println(input1);
        System.out.println("------------");
        System.out.println(input2);
    }
}
