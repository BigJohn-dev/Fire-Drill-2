import java.util.Scanner;

public class TaskThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalSum = 0;
        for(int i = 1; i <= 10; i++){
            System.out.print("Enter score "+ i +": ");
            int score = input.nextInt();
            totalSum += score;
        }
        double average = (double) totalSum / 10;

        System.out.println("Total sum of all ten scores = " + totalSum);
        System.out.println("The average of all ten scores = " + average);
    }
}
