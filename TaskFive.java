import java.util.Scanner;

public class TaskFive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalSum = 0;
        for(int i = 1; i <= 10; i++){
            System.out.print("Enter score "+ i +": ");
            int score = input.nextInt();
            if(score % 2 == 0) totalSum += score;
        }

        System.out.println("Total sum of all even numbers in the score = " + totalSum);
    }
}
