import java.util.*;

public enum Choice {
    ROCK,
    PAPER,
    SCISSORS,
    LIZARD,
    SPOCK;

    private List<Choice> beats;

    static {
        ROCK.beats = List.of(SCISSORS, LIZARD);
        PAPER.beats = List.of(ROCK, SPOCK);
        SCISSORS.beats = List.of(PAPER, LIZARD);
        LIZARD.beats = List.of(SPOCK, PAPER);
        SPOCK.beats = List.of(SCISSORS, ROCK);
    }

    public boolean beats(Choice other) {
        return beats.contains(other);
    }

    public static Choice fromString(String input) {
        try {
            return Choice.valueOf(input.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid play! Try: rock, paper, scissors, lizard ou spock.");
            return null;
        }
    }
}
