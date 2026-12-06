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
    private void load() {
        if (Files.exists(FILE_PATH)) {
            try {
                String[] data = Files.readString(FILE_PATH).split(";");

                highestRecord = new ScoreRecord(
                        data[0], Integer.parseInt(data[1].trim()));

            } catch (IOException | IllegalArgumentException |
                     IndexOutOfBoundsException e) {
                System.err.println("Não foi possível ler o recorde.");
            }
        }
    }

    /**
     * Saves the highest score to the file.
     */
    private void save() {
        try {
            Files.writeString(FILE_PATH, highestRecord.getPlayerName() + ";" + highestRecord.getScore());
        } catch (IOException e) {
            System.err.println("Não foi possível guardar o recorde.");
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