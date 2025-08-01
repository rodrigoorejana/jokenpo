import java.util.Scanner;

public class Utils {
    private static final Scanner scanner = new Scanner(System.in);

    public static Choice getPlayerChoice() {
        System.out.print("Digite sua jogada (rock, paper, scissors, lizard, spock): ");
        String input = scanner.nextLine();
        Choice choice = Choice.fromString(input);

        while (choice == null) {
            System.out.print("Tente novamente: ");
            input = scanner.nextLine();
            choice = Choice.fromString(input);
        }

        return choice;
    }

    public static Choice getComputerChoice() {
        Choice[] choices = Choice.values();
        return choices[(int) (Math.random() * choices.length)];
    }
}
