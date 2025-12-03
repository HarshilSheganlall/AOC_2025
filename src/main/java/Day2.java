import org.apache.commons.lang3.tuple.Pair;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.*;
import java.util.stream.Collectors;

public class Day2 {
    public static void main(String[] args) throws IOException, URISyntaxException, InterruptedException {
        input in = new input("https://adventofcode.com/2025/day/2/input");
        //Part1(in);
        Part2(in);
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
            hits.addAll( checkSequentialRepeating(Irange));
            //System.out.println(checkSymmetery(Irange));
        }
        System.out.println(hits);
        Set<Long> set = new HashSet<>(hits);
        hits=set.stream().toList();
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
            for (int j = 1; j <=sym.length()/2; j++) {
                //System.out.println("sym"+sym+"j"+j);
                if (isRepeating(sym,j)) {
                    hits.add(Long.valueOf(sym));
                    System.out.println("added"+sym);
                    //break;
                }
            }
        }
        return hits;
    }

    public static boolean isRepeating(String id, int length) {
        if (length <= 0 || id.length() % length != 0) return false;
        String check = id.substring(0, length);
        for (int i = length; i < id.length(); i += length) {
            if (!id.substring(i, i + length).equals(check)) {
                return false;
            }
        }
        return true;
    }

}
