import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;

import java.io.IOException;
import java.net.URISyntaxException;

public class Day4 {
    public static void main(String[] args) throws IOException, URISyntaxException, InterruptedException {
        input input = new input("https://adventofcode.com/2025/day/4/input");
//        input.setInput("..@@.@@@@.\n" +
//                "@@@.@.@.@@\n" +
//                "@@@@@.@.@@\n" +
//                "@.@@@@..@.\n" +
//                "@@.@@@@.@@\n" +
//                ".@@@@@@@.@\n" +
//                ".@.@.@.@@@\n" +
//                "@.@@@.@@@@\n" +
//                ".@@@@@@@@.\n" +
//                "@.@.@@@.@.");

        //Part1(input);
        Part2(input);
    }

    public static void Part1(input input){
        int hit=0;
        Character[][] grid= translateTo2d(input);
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[1].length; j++) {
                if(checkAccesibilty(grid,i,j) && grid[i][j]=='@'){
                    hit++;
                    grid[i][j]='X';
                    //System.out.println(i+""+j);
                }
            }
        }
        System.out.println(hit);
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[1].length; j++) {
                System.out.print(grid[i][j]);
            }
            System.out.println();
        }
    }

    public static void Part2(input input) {
        int hit=0;
        boolean notchanged=false;
        Character[][] grid= translateTo2d(input);
        do {
            notchanged=false;
            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[1].length; j++) {
                    if (checkAccesibilty(grid, i, j) && grid[i][j] == '@') {
                        hit++;
                        grid[i][j] = 'X';
                        //System.out.println(i+""+j);
                        notchanged = true;
                    }
                }
            }
        } while (notchanged);
        System.out.println(hit);
    }


        public static Character[][] translateTo2d(input input){
        String[] lines = input.input.split("\n");
        Character[][] grid = new Character[lines.length][lines[1].length()];

        for (int i = 0; i < lines.length; i++) {
            for (int j = 0; j < lines[1].length(); j++) {
                grid[i][j] = lines[i].charAt(j);
            }
        }
        return grid;
    }

    public static boolean checkAccesibilty(Character[][] grid, int row, int col){
        int paper=0;
        if (col!=0) {
            //check left
            if (grid[row][col - 1] == '@') paper++;
            if (row!=0){
                //check diagonal upleft
                if (grid[row - 1][col-1] == '@') paper++;
            }
            if (row!=grid.length-1){
                //check diagonal downleft
                if (grid[row + 1][col-1] == '@') paper++;
            }

        }
        if (col!= grid[0].length-1) {
            //check right
            if (grid[row][col + 1] == '@') paper++;
            if (row!=0){
                //check diagonal upright
                if (grid[row - 1][col+1] == '@') paper++;
            }
            if (row!=grid.length-1){
                //check diagonal downright
                if (grid[row + 1][col+1] == '@') paper++;
            }
        }
        if (row!=0){
            //check up
            if (grid[row - 1][col] == '@') paper++;
        }
        if (row!=grid.length-1){
            //check down
            if (grid[row + 1][col] == '@') paper++;
        }

        return paper < 4;
    }

//    public static Graph<String, DefaultEdge> translatToGraph(input input){
//        String[] lines = input.input.split("\n");
//        Graph<String, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);
//        for(int i = 0; i < lines.length; i++){
//            for(int j = 0; j < lines[i].length(); j++){
//                graph.addVertex(String.valueOf(lines[i].charAt(j)+i));
//                if (graph.vertexSet().size()>1) {
//                    graph.addEdge(lines[i].charAt(j), lines[i].charAt(j));
//                }
//                if(lines[i].charAt(j) == '@'){
//                }
//            }
//        }
//    }
//
//    public static Graph<String, DefaultEdge> addVerticies(String[] lines){
//        Graph<String, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);
//        int count=0;
//        for(String line : lines){
//            for(char c : line.toCharArray()){
//                graph.addVertex(String.valueOf(c)+count);
//            }
//        }
//        return graph;
//    }
//
//    public static Graph<String, DefaultEdge> addEdges(Graph<String, DefaultEdge> graph, String[] lines){
//        for(int i = 0; i < lines.length; i++){
//            for(int j = 0; j < lines[i].length(); j++){
//                if(lines[i].charAt(j+)){}
//            }
//        }
//    }
}
