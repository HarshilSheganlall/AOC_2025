import org.apache.commons.lang3.tuple.Pair;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.*;

public class Day5 {
    public static void main(String[] args) throws IOException, URISyntaxException, InterruptedException {
        input input = new input("https://adventofcode.com/2025/day/5/input");
//        input.setInput("3-5\n" +
//                "10-14\n" +
//                "16-20\n" +
//                "12-18\n" +
//                "\n" +
//                "1\n" +
//                "5\n" +
//                "8\n" +
//                "11\n" +
//                "17\n" +
//                "32");
       // Part1(input);
        Part2(input);
    }

    public static void Part1(input input) {
        String[] lines = input.input.split("\n");
        int hit=0;
        Pair<String[],String[]> sperated= separateRangeAndID(input);
        for (String id:sperated.getRight()) {
            if (checkFreshness(sperated.getLeft(),Long.parseLong(id))) hit++;
        }
        System.out.println(hit);
    }

    public static void Part2(input input) {
        Long numberOfFresh=0L;
        //Set<Long> numberOfFresh = new HashSet<Long>();
        Pair<String[],String[]> sperated= separateRangeAndID(input);
        Pair<Long,Long>[] mergedRanges= mergeRanges(sperated.getLeft());
        for (Pair<Long, Long> pranges:mergedRanges) {
            numberOfFresh+=pranges.getRight()-pranges.getLeft()+1;
        }
        System.out.println(numberOfFresh);
    }

    public static Pair<Long,Long>[] mergeRanges(String[] ranges) {

        List<Pair<Long, Long>> intervals = new ArrayList<>();
        for (String r : ranges) {
            intervals.add(interpretRange(r));
        }
        intervals.sort(Comparator.comparingLong(Pair::getLeft));

        Stack<Pair<Long,Long>> stack = new Stack<>();
        for (Pair<Long, Long> prange:intervals) {

            if (stack.isEmpty()) stack.push(prange);
            Pair<Long, Long> top = stack.peek();
            //if the range min is less than the stack max
            if (prange.getLeft()<=top.getRight()+1) {
                long mergedLeft = Math.min(top.getLeft(), prange.getLeft());
                long mergedRight = Math.max(top.getRight(), prange.getRight());
                stack.pop();
                stack.push(Pair.of(mergedLeft, mergedRight));
            }else {
                stack.push(prange);
            }
        }
        System.out.println(stack);
        return stack.toArray(new Pair[0]);
    }


    public static Pair<String[],String[]> separateRangeAndID(input input) {
        String[] lines = input.input.split("\n");
        List<String> ranges= new ArrayList<>();
        List<String> ids = new ArrayList<>();
        int i =0;
        do {
            ranges.add(lines[i]);
            i++;
        }while (!lines[i].isEmpty());

        i++;
        while (i < lines.length) {
            ids.add(lines[i]);
            i++;
        }
        return Pair.of(ranges.toArray(new String[0]),ids.toArray(new String[0]));
    }

    public static boolean checkFreshness (String[] ranges,Long id){
        for (String range : ranges) {
            Pair<Long,Long> iRange= interpretRange(range);
            if(id>=iRange.getLeft() && id<=iRange.getRight()){
                return true;
            }
        }
        return false;
    }

    public static Pair<Long,Long> interpretRange(String range){
        range = range.trim();
        String[] arrayrange=range.split("-");
        return Pair.of(Long.parseLong(arrayrange[0]),Long.parseLong(arrayrange[1]));
    }
}
