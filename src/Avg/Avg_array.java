package Avg;

public class Avg_array {
    public static void main (String [] args) {
        int[] scores = {29, 45, 89, 274, 73, 21, 10, 57, 61};
        int total = 0;

        for (int i = 0; i < scores.length; i++) {
            total = total + scores[i];
        }
        float average = (float) total / scores.length;

        System.out.println("Total : " + total);
        System.out.println("Average : " + average);

    }
}
/*
import java.util.ArrayList;

public class GetElement {
    public static void main(String[] args) {
        ArrayList<String> colours = new ArrayList<String>();
        colours.add("Red");
        colours.add("Green");
        colours.add("Blue");

        int index = 1;

        if (index >= 0 && index < colours.size()) {
            System.out.println("Element at " + index + " : " + colours.get(index));
        } else {
            System.out.println("Index " + index + " is out of range");
        }
*/