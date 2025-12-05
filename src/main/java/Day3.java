import org.apache.commons.lang3.tuple.Pair;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.*;

public class Day3 {


    public static void main(String[] args) throws IOException, URISyntaxException, InterruptedException {
        input input = new input("https://adventofcode.com/2025/day/3/input");
//        input.setInput("987654321111111\n" +
//                "811111111111119\n" +
//                "234234234234278\n" +
//                "818181911112111");
        Part1(input);
        //Part1Alt(input);
        Part2(input);
    }

    public static void Part1(input input) {
        String[] inputArr= input.input.split("\n");
        int sum=0;
        for(String line : inputArr) {

            int[] nums = line.chars().map(c -> c - '0').toArray();
            int highest = -1;
            int highestIndex=0;
            int secondHighest = 0;
            boolean rev=false;

            for (int i=0;i<nums.length;i++) {
                if (nums[i] > highest) {
                    highest = nums[i];
                    highestIndex = i;
                }
            }
            if(highestIndex== nums.length-1){
                secondHighest=highest;
                highest=0;
                for (int i=0;i<nums.length-1;i++) {
                    if (nums[i] > highest) {
                        highest = nums[i];
                    }
                }
            }else {
                for (int i=highestIndex+1;i<nums.length;i++) {
                    if (nums[i] > secondHighest) {
                        secondHighest = nums[i];
                    }
                }
            }
            sum= sum +Integer.parseInt(String.valueOf(highest)+String.valueOf(secondHighest));
            System.out.println(highest+""+secondHighest);

        }
        System.out.println(sum);

    }

    public static void Part2(input input) {
        String[] inputArr= input.input.split("\n");
        Long sum= 0L;

        for(String line : inputArr) {
            int[] nums = line.chars().map(c -> c - '0').toArray();
//            int maxJoltage;
//            Pair <Integer,Integer>initial=findHighest(nums,0,nums.length-1);
//            maxJoltage=initial.getLeft();
//
//            if (initial.getRight()>nums.length-12){
//                for (int i=0;i< nums.length-13;i++) {
//
//                }
//            } else if (initial.getRight() == nums.length - 12) {
//                for (int i= nums.length-13;i< nums.length;i++) {
//                    maxJoltage=
//                }
//            }

//            Stack<Integer> maxJoltage = new Stack<>();
//            Pair <Integer,Integer>initial=findHighest(nums,0,nums.length-1);
//            for (int i=0;i<nums.length;i++) {
//                if (nums[i] > maxJoltage.peek()) {
//                    maxJoltage.push(nums[i]);
//                }
//            }
            int result=(int) Long.parseLong(pickLargestKDigits(line,12));
            String rs= pickLargestKDigits(line,12);
            System.out.println(rs);
            System.out.println(result);

            sum+=Long.parseLong(pickLargestKDigits(line,12));

        }
        System.out.println(sum);
    }

    public static Pair<Integer,Integer> findHighest(int[] nums, int startIndex,int endIndex) {
        int highest = -1;
        int highestIndex=0;
        for (int i=0;i<nums.length;i++) {
            if (nums[i] > highest) {
                highest = nums[i];
                highestIndex = i;
            }
        }
        return Pair.of(highest,highestIndex);
    }

    public static String pickLargestKDigits(String s, int k) {
        int n = s.length();
        int toRemove = n - k;

        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            while (toRemove > 0 && !stack.isEmpty() && stack.peekLast() < c) {
                stack.removeLast();
                toRemove--;
            }
            stack.addLast(c);
        }

        // If there are still removals left, remove from the end
        while (toRemove > 0) {
            stack.removeLast();
            toRemove--;
        }

        // Build result of exactly k digits
        StringBuilder result = new StringBuilder();
        int count = 0;
        for (char c : stack) {
            if (count == k) break;
            result.append(c);
            count++;
        }

        return result.toString();
    }
}
