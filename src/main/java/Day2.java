import org.apache.commons.lang3.tuple.Pair;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class Day2 {
    public static void main(String[] args) throws IOException, URISyntaxException, InterruptedException {
        input in = new input("https://adventofcode.com/2025/day/2/input");
        Part1(in);
    }

    public static void Part1(input input){
        String[] ranges= splitInputForRanges(input.input);
        List<Long> hits = new ArrayList<>();
        for (String range : ranges) {
            Pair<Long,Long> Irange= interpret(range);
            System.out.println(Irange);
            hits.addAll( checkSymmetery(Irange));
            //System.out.println(checkSymmetery(Irange));
        }
        System.out.println(hits);

        Long sum = 0L;
        for (Long hit: hits) {
            sum += hit;
        }
        System.out.println(sum);
    }

    public static String[] splitInputForRanges(String input){
        return input.split(",");
    }

    public static Pair<Long,Long> interpret(String range){
        range = range.trim();
        String[] arrayrange=range.split("-");
        return Pair.of(Long.parseLong(arrayrange[0]),Long.parseLong(arrayrange[1]));
    }
    public static List<Long> checkSymmetery(Pair<Long,Long> range){
        List<Long> hits= new ArrayList<>();
        for (long i = range.getLeft(); i <= range.getRight(); i++) {
            String sym=Long.toString(i);
            boolean b = !(sym.length() % 2 == 1);
            if (!(sym.length() % 2 == 1)) {
                if (sym.substring(0, (sym.length() / 2)).equals(sym.substring(sym.length() / 2))) hits.add(i);
                //System.out.println("comparing"+sym.substring(0,(sym.length()/2))+"And"+sym.substring(sym.length()/2));
            }
        }
        return hits;
    }

    public static void Part2(input input){
        String[] ranges= splitInputForRanges(input.input);
        List<Long> hits = new ArrayList<>();
        for (String range : ranges) {
            Pair<Long,Long> Irange= interpret(range);
            System.out.println(Irange);
            hits.addAll( checkSymmetery(Irange));
            //System.out.println(checkSymmetery(Irange));
        }
        System.out.println(hits);

        Long sum = 0L;
        for (Long hit: hits) {
            sum += hit;
        }
        System.out.println(sum);
    }

    public static List<Long> checkSequentialRepeating(Pair<Long,Long> range){
        List<Long> hits= new ArrayList<>();
        for (long i = range.getLeft(); i <= range.getRight(); i++) {
            String sym=Long.toString(i);
            Queue<Character> csym = new ArrayDeque<>();
            for (int j = 0; j <=sym.length()/2; j++) {

            }
        }
        return hits;
    }
}
