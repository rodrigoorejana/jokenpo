import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain){
            Choice player = Utils.getPlayerChoice();
            Choice computer = Utils.getComputerChoice();

            System.out.println("You chose: " + player);
            System.out.println("Computer chose: " + computer);

            if (player == computer) {
                System.out.println("Tie!");
            } else if (player.beats(computer)) {
                System.out.println("You win!");
            } else {
                System.out.println("You Lose!");
            }
            System.out.println("\nDo you want to play again? (y/n)");
            String answer = scanner.nextLine().trim().toLowerCase();
            playAgain = answer.equals("y");
            System.out.println();
        }
        System.out.println("Thank you for playing");
        scanner.close();
    }
}
