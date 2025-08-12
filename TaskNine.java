import java.util.Scanner;

public class TaskNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalSum = 0;
        for(int i = 1; i <= 10; i++){
            System.out.print("Enter score "+ i +": ");
            int score = input.nextInt();
            if(score < 0 || score > 100) {
                System.out.println("Invalid score input.");
                continue;
            }
            totalSum += score;
        }

        System.out.println("Total sum valid scores = " + totalSum);
    }
}
