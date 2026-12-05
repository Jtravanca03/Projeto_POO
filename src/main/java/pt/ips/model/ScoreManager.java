package pt.ips.model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Manages the highest score of the game.
 */
public class ScoreManager {

    private static final Path FILE_PATH = Path.of("scores.txt");
    private ScoreRecord highestRecord;

    public ScoreManager() {
        load();
    }

    /**
     * Loads the highest score from the file.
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
     * Saves the highest score to the file.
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
     * Updates the highest score if the new score is higher.
     *
     * @param name The player's name.
     * @param score The player's score.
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
     * Returns the highest score record.
     *
     * @return The highest score record.
     */
    public ScoreRecord getHighestRecord() {
        return highestRecord;
    }
}