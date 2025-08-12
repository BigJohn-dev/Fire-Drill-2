import java.util.Scanner;

public class TaskTen {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalSum = 0;
        int count = 0;

        for(int i = 1; i <= 10; i++){
            System.out.print("Enter score "+ i +": ");
            int score = input.nextInt();
            if(score < 0 || score > 100) {
                System.out.println("Invalid score input.");
                continue;
            }
            totalSum += score;
            count += 1;
        }
        double average = (double) totalSum / count;
        System.out.println("The average of all valid scores = " + average);
    }
}
