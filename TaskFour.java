import java.util.Scanner;

public class TaskFour {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalSum = 0;
        for(int i = 1; i <= 10; i++){
            System.out.print("Enter score "+ i +": ");
            int score = input.nextInt();
            if(i % 2 == 0) totalSum += score;
        }
        System.out.println("Total sum of all ten scores at even indexes = " + totalSum);
    }
}
