package pt.ips.model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Manages persistence and updates for the highest recorded game score,
 * reading from and writing to a local semicolon-delimited text file ({@code scores.txt}).
 */
public class ScoreManager {

    private static final Path FILE_PATH = Path.of("scores.txt");
    private ScoreRecord highestRecord;

    /**
     * Creates a new score manager and attempts to load any existing highest score from disk.
     */
    public ScoreManager() {
        load();
    }

    /**
     * Loads the highest recorded score from {@code scores.txt} if the file exists.
     * Logs an error message to standard output if the file cannot be read or parsed.
     */
    public void load() {
        if (Files.exists(FILE_PATH)) {
            try {
                String[] data = Files.readString(FILE_PATH).split(";");

                highestRecord = new ScoreRecord(
                        data[0], Integer.parseInt(data[1].trim()));

            } catch (IOException | IllegalArgumentException |
                     IndexOutOfBoundsException e) {
                System.out.println("Error loading score.");
            }
        }
    }

    /**
     * Saves the current highest {@link ScoreRecord} to {@code scores.txt} in {@code name;score} format.
     * Does nothing if no record has been set yet.
     */
    public void save() {
        if (highestRecord != null) {
            try {
                Files.writeString(FILE_PATH,
                        highestRecord.getPlayerName() + ";" +
                                highestRecord.getScore());

            } catch (IOException e) {
                System.out.println("Error saving score.");
            }
        }
    }

    /**
     * Evaluates a player's score and updates the highest record if the new score exceeds
     * the current record, persisting the updated record to disk.
     *
     * @param name  the player's display name; must not contain semicolons or newline characters
     * @param score the score achieved by the player
     * @throws IllegalArgumentException if {@code name} contains {@code ';'}, {@code '\n'}, or {@code '\r'},
     *                                  or if {@link ScoreRecord} validation fails
     */
    public void updateRecord(String name, int score) {
        ScoreRecord record = new ScoreRecord(name, score);

        if (name.contains(";") || name.contains("\n") ||
                name.contains("\r")) {
            throw new IllegalArgumentException("Invalid name.");
        }

        if (highestRecord == null ||
                score > highestRecord.getScore()) {

            highestRecord = record;
            save();
        }
    }

    /**
     * Returns the highest score record currently stored in memory.
     *
     * @return the highest {@link ScoreRecord}, or {@code null} if no score has been recorded yet
     */
    public ScoreRecord getHighestRecord() {
        return highestRecord;
    }
}