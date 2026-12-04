package pt.ips.model;

import pt.ips.model.GameConfiguration;
import pt.ips.model.GameCharacter;
import pt.ips.model.ScoreRecord;

public class TestModel {

    public static void main(String[] args) {

        // Test GameConfiguration
        System.out.println("=== GameConfiguration ===");

        GameConfiguration config = new GameConfiguration("Normal");

        System.out.println("Difficulty: " + config.getDifficulty());
        System.out.println("Initial HP: " + config.getInitialHp());
        System.out.println("Defense bonus: " + config.getDefenseBonus());
        System.out.println("Max rounds: " + config.getMaxRounds());
        System.out.println("Cards per player: " + config.getCardsPerPlayer());

        // Test GameCharacter
        System.out.println("\n=== GameCharacter ===");

        GameCharacter character = new GameCharacter(config.getInitialHp());

        System.out.println("Initial HP: " + character.getCurrentHp());

        character.takeDamage(10);

        System.out.println("Current HP: " + character.getCurrentHp());
        System.out.println("Alive: " + character.isAlive());

        character.takeDamage(50);

        System.out.println("Current HP: " + character.getCurrentHp());
        System.out.println("Alive: " + character.isAlive());

        // Test ScoreRecord
        System.out.println("\n=== ScoreRecord ===");

        ScoreRecord record = new ScoreRecord("Player 1", 25);

        System.out.println("Player: " + record.getPlayerName());
        System.out.println("Score: " + record.getScore());

        System.out.println("\n=== Exception Tests ===");

        try {
            new GameConfiguration("Easy");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: " + e.getMessage());
        }

        try {
            new GameCharacter(0);
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: " + e.getMessage());
        }

        try {
            character.takeDamage(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: " + e.getMessage());
        }

        try {
            new ScoreRecord(null, 25);
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: " + e.getMessage());
        }

        try {
            new ScoreRecord("   ", 25);
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: " + e.getMessage());
        }

        try {
            new ScoreRecord("Player 1", -10);
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: " + e.getMessage());
        }

        System.out.println("\n=== Final Tests ===");

        GameConfiguration hardConfig = new GameConfiguration("Hard");

        System.out.println("Difficulty: " + hardConfig.getDifficulty());
        System.out.println("Initial HP: " + hardConfig.getInitialHp());
        System.out.println("Defense bonus: " + hardConfig.getDefenseBonus());
        System.out.println("Max rounds: " + hardConfig.getMaxRounds());
        System.out.println("Cards per player: " + hardConfig.getCardsPerPlayer());

        GameCharacter hardCharacter = new GameCharacter(hardConfig.getInitialHp());

        hardCharacter.takeDamage(0);
        System.out.println("HP after zero damage: " + hardCharacter.getCurrentHp());

        hardCharacter.takeDamage(20);
        System.out.println("HP after lethal damage: " + hardCharacter.getCurrentHp());
        System.out.println("Alive: " + hardCharacter.isAlive());

        ScoreRecord zeroRecord = new ScoreRecord("Player 2", 0);
        System.out.println("Zero score: " + zeroRecord.getScore());

        try {
            new ScoreRecord("", 25);
            System.out.println("FAIL: Empty name accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: " + e.getMessage());
        }

    }
}


