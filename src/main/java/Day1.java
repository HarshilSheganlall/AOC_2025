import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.LinkedList;
import org.apache.commons.lang3.tuple.Pair;


public class Day1 {
    public static void main(String[] args) throws IOException, URISyntaxException, InterruptedException {
        input in = new input("https://adventofcode.com/2025/day/1/input");
        Day1(in);
        Day1Part2(in);
    }

    public static void Day1(input input){
        LinkedList<String> list = new LinkedList<>();
        CircularDoublyLinkedList<Integer> dial = new CircularDoublyLinkedList<Integer>();

        int LandedZero=0;

        for (int i = 0; i <100; i++) {
            dial.add(i);
        }
        for (int i = 0; i <50; i++) {
            dial.moveNext();
        }
        System.out.println("Starting dial");
        dial.printCurrent();

        String data = input.getInput();
        if (data == null) {
            System.err.println("Failed to fetch input!");
            return;
        }

        String[] lines = data.split("\n");
        list = new LinkedList<>(Arrays.asList(lines));

        for(String instruction : list){
            Pair<String, Integer> inteperated=inteperate(instruction);
            if (inteperated.getLeft().equals("left")){
                for (int i = 0; i < inteperated.getRight(); i++) {
                    dial.movePrev();
                }
                dial.printCurrent();
            }else if (inteperated.getLeft().equals("right")){
                for (int i = 0; i < inteperated.getRight(); i++) {
                    dial.moveNext();
                }
                dial.printCurrent();
            }
            if (dial.getCurrent().value==0 ) LandedZero++;
        }

        dial.printCurrent();
        System.out.println(LandedZero);
    }
    public static void Day1Part2(input input){
        LinkedList<String> list = new LinkedList<>();
        CircularDoublyLinkedList<Integer> dial = new CircularDoublyLinkedList<Integer>();

        int HitZero=0;

        for (int i = 0; i <100; i++) {
            dial.add(i);
        }
        for (int i = 0; i <50; i++) {
            dial.moveNext();
        }
        System.out.println("Starting dial");
        dial.printCurrent();

        String data = input.getInput();
        if (data == null) {
            System.err.println("Failed to fetch input!");
            return;
        }

        String[] lines = data.split("\n");
        list = new LinkedList<>(Arrays.asList(lines));

        for(String instruction : list){
            Pair<String, Integer> inteperated=inteperate(instruction);
            if (inteperated.getLeft().equals("left")){
                for (int i = 0; i < inteperated.getRight(); i++) {
                    dial.movePrev();
                    if (dial.getCurrent().value==0 ) HitZero++;
                }
                dial.printCurrent();
            }else if (inteperated.getLeft().equals("right")){
                for (int i = 0; i < inteperated.getRight(); i++) {
                    dial.moveNext();
                    if (dial.getCurrent().value==0 ) HitZero++;
                }
                dial.printCurrent();
            }
        }

        dial.printCurrent();
        System.out.println(HitZero);
    }


    private static Pair<String, Integer> inteperate(String intruction){
        String direction= String.valueOf(intruction.charAt(0));
        int index= Integer.parseInt(intruction.substring(1));
        direction= direction.equals("L") ? "left" : "right";
        return Pair.of(direction, index);
    }
}
