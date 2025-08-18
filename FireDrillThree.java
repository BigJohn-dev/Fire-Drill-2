import java.util.Scanner;
import java.util.Arrays;

public class FireDrillThree{

    public static void taskOne() {
        Scanner input = new Scanner(System.in);
        int[] newArray = new int[10];
        int scores;
        System.out.println("Enter your Scores: ");
        for (int i = 0; i < newArray.length; i++) {
            scores = input.nextInt();
            newArray[i] = scores;
        }
        System.out.println(Arrays.toString(newArray));

    }

    public static void taskTwo(){
                Scanner input = new Scanner(System.in);
        int[] newArray = new int[10];
        int scores;
        System.out.println("Enter your Scores: ");
        for (int i = 0; i < newArray.length; i++) {
            scores = input.nextInt();
            newArray[i] = scores;
        }

        System.out.println("Scores entered: ");
        for (int score : newArray) {
            System.out.println(score);
        }
    }

    public static void taskThree(){
        Scanner input = new Scanner(System.in);
        int[] newArray = new int[10];
        int scores;
        System.out.println("Enter your Scores: ");
        for (int i = 0; i < newArray.length; i++) {
            scores = input.nextInt();
            newArray[i] = scores;
        }
        System.out.println(Arrays.toString(newArray));
    }

    public static void taskFour(){
            Scanner input = new Scanner(System.in);
        int[] newArray = new int[10];
        int scores;

        System.out.println("Enter your Scores: ");
        for (int i = 0; i < newArray.length; i++) {
            scores = input.nextInt();
            newArray[i] = scores;
        }

        System.out.println("Scores at even indices:");
        for (int i = 0; i < newArray.length; i += 2) {
            System.out.println("Index " + i + ": " + newArray[i]);
        }

    }
}
