
package pt.ips.model;

/**
 * Represents a player's score record.
 */
public class ScoreRecord {

    private final String playerName;
    private final int score;

    /**
     * Creates a score record with the player's name and score.
     *
     * @param playerName The name of the player.
     * @param score      The score achieved by the player.
     * @throws IllegalArgumentException If the name is invalid
     *                                  or the score is negative.
     */
    public ScoreRecord(String playerName, int score) {
        if (!Player.isValidName(playerName)) {
            throw new IllegalArgumentException("Nome de jogador inválido.");
        }

        if (score < 0) {
            throw new IllegalArgumentException("A pontuação não pode ser negativa.");
        }

        this.score = score;
        this.playerName = playerName;
    }

    /**
     * Returns the player's name.
     *
     * @return The name of the player.
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * Returns the player's score.
     *
     * @return The score achieved by the player.
     */
    public int getScore() {
        return score;
    }
}
