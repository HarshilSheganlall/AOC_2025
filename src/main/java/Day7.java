import org.apache.commons.lang3.tuple.Pair;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Objects;

public class Day7 {


    public static void main(String[] args) throws IOException, URISyntaxException, InterruptedException {
        input input = new input("https://adventofcode.com/2025/day/7/input");
        input.setInput(".......S.......\n" +
                ".......|.......\n" +
                "......|^|......\n" +
                "......|.|......\n" +
                ".....|^|^|.....\n" +
                ".....|.|.|.....\n" +
                "....|^|^|^|....\n" +
                "....|.|.|.|....\n" +
                "...|^|^|||^|...\n" +
                "...|.|.|||.|...\n" +
                "..|^|^|||^|^|..\n" +
                "..|.|.|||.|.|..\n" +
                ".|^|||^||.||^|.\n" +
                ".|.|||.||.||.|.\n" +
                "|^|^|^|^|^|||^|\n" +
                "|.|.|.|.|.|||.|");
       // Part1(input);
        Part2(input);
    }
    static int count = 0;
    static Long[][] memo;


    public static void Part1(input input){
        int count = 0;
        String[] lines= input.input.split("\n");
        String[][] grid=new String[lines.length][lines[0].length()];

        for (int i = 0; i < lines.length; i++) {
            for (int j = 0; j < lines[1].length(); j++) {
                grid[i][j] = String.valueOf(lines[i].charAt(j));
            }
        }


        Pair<Integer,Integer> start=Pair.of(lines[0].indexOf("S"),0);

        System.out.println(start);
        grid[1][start.getLeft()] = "|";
        for (int i = 0; i < lines.length; i++) {
            for (int j = 0; j < lines[1].length(); j++) {
                if (grid[i][j].equals("^") && (Objects.equals(grid[i-1][j], "|")||(Objects.equals(grid[i-1][j], "S")))) {
                    split(grid,Pair.of(i,j));
                    count++;
                }else {
                    continueg(grid,Pair.of(i,j));
                }
            }
        }
        System.out.println(count);

        for (int i = 0; i < lines.length; i++) {
            for (int j = 0; j < lines[1].length(); j++) {
                System.out.print(grid[i][j]);
            }
            System.out.println();
        }

    }

    public static void Part2(input input){
        int count = 0;
        String[] lines= input.input.split("\n");
        String[][] grid=new String[lines.length][lines[0].length()];

        for (int i = 0; i < lines.length; i++) {
            for (int j = 0; j < lines[1].length(); j++) {
                grid[i][j] = String.valueOf(lines[i].charAt(j));
            }
        }


        Pair<Integer, Integer> start = findStart(grid);

        System.out.println(start);
        grid[1][start.getLeft()] = "|";
        for (int i = 0; i < lines.length; i++) {
            for (int j = 0; j < lines[1].length(); j++) {
                if (grid[i][j].equals("^") && (Objects.equals(grid[i-1][j], "|")||(Objects.equals(grid[i-1][j], "S")))) {
                    split(grid,Pair.of(i,j));
                    count++;
                }else {
                    continueg(grid,Pair.of(i,j));
                }
            }
        }
        int rows = grid.length;
        int cols = grid[0].length;
        int startRow = start.getRight();
        int startCol = start.getLeft();
        long[][] ways = new long[rows][cols];

        ways[startRow][startCol] = 1;

        for (int r = startRow; r < rows - 1; r++) {
            for (int c = 0; c < cols; c++) {
                long w = ways[r][c];
                if (w == 0) continue;

                String cell = grid[r][c];

                if (cell.equals("|") || cell.equals("S")) {
                    add(ways, r+1, c-1, w);
                    add(ways, r+1, c,   w);
                    add(ways, r+1, c+1, w);
                } else if (cell.equals("^")) {
                    add(ways, r+1, c, w);
                }
            }
        }
        System.out.println(ways.length);
    }

    static void add(long[][] ways, int r, int c, long v) {
        if (r >= 0 && r < ways.length && c >= 0 && c < ways[0].length) {
            ways[r][c] += v;
        }
    }

    static Pair<Integer, Integer> findStart(String[][] grid) {
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c].equals("S")) {
                    return Pair.of(c, r);
                }
            }
        }
        throw new IllegalStateException("S not found");
    }





    public static String[][] split(String[][] input, Pair<Integer, Integer> cord){
        Integer x= cord.getLeft();
        Integer y= cord.getRight();
        if ((x>-1)&& (x<input[1].length) && (y>-1)&& (y<input.length) && Objects.equals(input[x][y], "^")){
            input[x][y-1]= "|";
            input[x][y+1]= "|";
        }
        return input;
    }

    public static String[][] continueg(String[][] grid,Pair<Integer, Integer> cord){
        if ((cord.getRight()+1<= grid[0].length-1)&&grid[cord.getLeft()][cord.getRight()].equals(".")){
            if ((cord.getLeft()-1>0)&& grid[cord.getLeft()-1][cord.getRight()].equals("|")){
                grid[cord.getLeft()][cord.getRight()]= "|";
            }
        }
        return grid;
    }

}
