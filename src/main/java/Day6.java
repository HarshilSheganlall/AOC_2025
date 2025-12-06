import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day6 {
    public enum Operation{
        PLUS('+'),
        MINUS('-'),
        MULTIPLY('*'),
        DIVIDE('/');

        private final char symbol;

        Operation(char symbol) {
            this.symbol = symbol;
        }

        public char getSymbol() {
            return symbol;
        }

        public static Operation fromSymbol(char symbol) {
            for (Operation op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operation: " + symbol);
        }
    };

        public static void main(String[] args) throws IOException, URISyntaxException, InterruptedException {
        input input = new input("https://adventofcode.com/2025/day/6/input");
        input.setInput("123 328  51 64 \n" +
                " 45 64  387 23 \n" +
                "  6 98  215 314\n" +
                "*   +   *   + ");
        // Part1(input);
        Part2(input);
    }

    public static void Part1(input input) {
        String[] lines= input.input.split("\n");
        String[][] matrix = translateTo2d(input);
        matrix=transpose(matrix);


        Long sum=0L;
        for (int i = 0; i <matrix.length; i++) {
            //System.out.println(matrix[i][matrix[i].length-1]);
            //Operation operation = Operation.valueOf(matrix[i][matrix[i].length-1]);
            Operation operation = Operation.fromSymbol(matrix[i][matrix[i].length-1].charAt(0));
            sum+= computeArithmetic(matrix[i],operation);
        }
        System.out.println(sum);
    }
    public static void Part2(input input) {
        String[] lines= input.input.split("\n");
        String[][] matrix = translateTo2d(input);
        matrix=transpose(matrix);


        Long sum=0L;
        for (int i = 0; i <matrix.length; i++) {
            Operation operation = Operation.fromSymbol(matrix[i][matrix[i].length-1].charAt(0));
            String[] arr = Arrays.copyOf(matrix[i],matrix[i].length);
            sum+= seprateProblemsAndCompute(arr,operation);
            System.out.println(sum);

        }
        //System.out.println(sum);
    }


    public static Long seprateProblemsAndCompute(String[] problems, Operation operation) {
        //String[] lines = problems.split("\n");
        Long result = 0L;
        System.out.println(Arrays.toString(problems));
        int higest= getHighestDigitCountFromArray(problems);
        System.out.println(higest);
        String[][] grid = new String[problems.length][higest];

        for (int i = 0; i < problems.length; i++) {
            for (int j = problems[i].length()-1; j >=0 ; j--) {
                grid[i][j] = String.valueOf(problems[i].charAt(j));
            }
        }

        String[] finalproblem= new String[problems.length];
        for (String[] line : grid) {
            for (int i = 0; i < line.length; i++) {
                if (line[i]==null) {
                    line[i]="0";
                }
            }
        }
        System.out.println();

        grid=shiftRightDiagonal(grid);

        List<String> finallist=new ArrayList<>();
        for (int i = 0; i <grid[0].length; i++) {
        List<String> inlinproblem=new ArrayList<String>();
            for (int j = 0; j < grid.length; j++) {
                inlinproblem.add(grid[j][i]);
            }
            String[] arr = shiftRightMax(inlinproblem.toArray(new String[0]));
            finallist.add(String.join("", arr));
        }

        System.out.println(finallist);

        System.out.println(operation.getSymbol());
        result=computeArithmetic(finallist.toArray(new String[0]),operation);

        return result;
    }

    public static String[] shiftRightMax(String[] arr) {
        int length = arr.length;
        String[] result = new String[length];

        // Count how many trailing "0" or empty elements we can shift past
        int lastIndex = -1;
        for (int i = 0; i < length; i++) {
            if (!arr[i].equals("0") && !arr[i].isEmpty()) {
                lastIndex = i;
            }
        }

        if (lastIndex == -1) {
            // All elements are zero/empty, nothing to shift
            return arr.clone();
        }

        // Compute maximum shift
        int shift = length - 1 - lastIndex;

        // Fill leading zeros
        for (int i = 0; i < shift; i++) {
            result[i] = "0";
        }

        // Copy elements
        for (int i = 0; i <= lastIndex; i++) {
            result[i + shift] = arr[i];
        }

        // Fill remaining with "0" if needed
        for (int i = 0; i < length; i++) {
            if (result[i] == null) result[i] = "0";
        }

        return result;
    }



    public static String[][] shiftRightDiagonal(String[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        String[][] result = new String[rows][cols];

        for (int i = 0; i < rows; i++) {
            // Fill leading zeros
            for (int j = 0; j < i; j++) {
                result[i][j] = "0";
            }
            // Copy remaining values from original row
            for (int j = i; j < cols; j++) {
                result[i][j] = grid[i][j - i];
            }
        }

        return result;
    }


    public static int getHighestDigitCountFromArray(String[] input) {
        int highest = 0;
        for(String line : input) {
            if (line.length() > highest) {
                highest = line.length();
            }
        }
        return highest;
    }

    public static Long computeArithmetic(String[] problem, Operation sign){
        Long result = 0L;

        if (sign == Operation.MULTIPLY) result= 1L;
        if (sign == Operation.DIVIDE) result= 1L;

        for (int i = 0; i <problem.length; i++) {
            if (sign == Operation.MULTIPLY){
                //System.out.println(problem[i]);
                result *= Integer.parseInt(problem[i]);
            }
            else if (sign == Operation.MINUS){
                result -= Integer.parseInt(problem[i]);
            }
            else if (sign == Operation.DIVIDE){
                result /= Integer.parseInt(problem[i]);
            }else if (sign == Operation.PLUS){
                result += Integer.parseInt(problem[i]);
            }
        }
        System.out.println("result"+result);
        return result;
    }

    public static String[][] transpose(String[][] input) {
        int rows = input.length;
        int cols = input[0].length;

        String[][] result = new String[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = input[i][j];
            }
        }
//        for (String[] line : result) {
//            for (String word : line) {
//                System.out.print("{"+word+"}");
//            }
//            System.out.println();
//        }
        return result;
    }

    public static String[][] translateTo2d(input input){
        String[] lines = input.input.split("\n");
        String[][] grid = new String[lines.length][lines[1].length()-1];


        for (int i = 0; i <lines.length; i++) {
            String[] row= lines[i].trim().split(" +");
            //System.out.println(lines[i]);
            //System.out.println(Arrays.toString(row));
            grid[i] = row;
        }

        return grid;
    }
//    public static String[][] translateTo2dPart2(input input){
//        String[] lines = input.input.split("\n");
//        String[][] grid = new String[lines.length][lines[1].length()-1];
//
//
//        for (int i = 0; i <lines.length; i++) {
//            String[] row= lines[i].trim().split(" +");
//            System.out.println(lines[i]);
//            //System.out.println(Arrays.toString(row));
//            grid[i] = row;
//        }
//
//        return grid;
//    }
}
