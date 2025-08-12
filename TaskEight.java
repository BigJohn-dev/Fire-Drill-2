import java.util.Scanner;

public class TaskEight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalSum = 0;

        for (int i = 0; i < 10; ) {
            System.out.print("Enter score " + (i + 1) + ": ");
            int score = input.nextInt();
            if (score < 0 || score > 100) {
                System.out.println("Invalid score input.");
                continue;
            }
            totalSum += score;
            i++;
        }

        System.out.println("Total sum of all ten scores = " + totalSum);
    }
}