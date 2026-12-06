package pt.ips.model;

/** Runs model checks from the command line without a test framework. */
public class TestModel {

    public static void main(String[] args) {
        GameConfiguration normal = new GameConfiguration("Normal");
        GameConfiguration hard = new GameConfiguration("Hard");
        check(normal.getDifficulty().equals("Normal") && normal.getInitialHp() == 30
                && normal.getDefenseBonus() == 2, "Dificuldade normal");
        check(hard.getDifficulty().equals("Hard") && hard.getInitialHp() == 20
                && hard.getDefenseBonus() == 1, "Dificuldade difícil");
        for (GameConfiguration config : new GameConfiguration[] { normal, hard }) {
            check(config.getMaxRounds() == 10 && config.getCardsPerPlayer() == 5,
                    "Número de rondas e cartas");
        }

        GameCharacter character = new GameCharacter(normal.getInitialHp());
        check(character.getCurrentHp() == 30 && character.isAlive(), "Pontos de vida iniciais");
        character.takeDamage(10);
        check(character.getCurrentHp() == 20 && character.isAlive(), "Dano parcial");
        character.takeDamage(50);
        check(character.getCurrentHp() == 0 && !character.isAlive(), "Dano superior à vida restante");

        GameCharacter hardCharacter = new GameCharacter(hard.getInitialHp());
        hardCharacter.takeDamage(0);
        check(hardCharacter.getCurrentHp() == 20, "Dano nulo");
        hardCharacter.takeDamage(20);
        check(hardCharacter.getCurrentHp() == 0 && !hardCharacter.isAlive(), "Dano letal");

        Card attack = new AttackCard("Mago", 5, PowerType.AP);
        Card defense = new DefenseCard("Rei", 5, PowerType.AP);
        check(attack.calculateForce(3, 0) == 8 && defense.calculateForce(3, 2) == 10,
                "Força das cartas");
        check(attack.calculateDamage(defense) == 5, "Dano de ataque");
        check(defense.calculateDamage(attack) == 2 && defense.calculateDamage(defense) == 0,
                "Dano de defesa consoante a carta adversária");

        ScoreRecord record = new ScoreRecord("Jogador 1", 25);
        check(record.getPlayerName().equals("Jogador 1") && record.getScore() == 25,
                "Nome e pontuação do recorde");
        check(new ScoreRecord("Jogador 2", 0).getScore() == 0, "Recorde de zero pontos");

        expectInvalid(() -> new GameConfiguration("Easy"), "Dificuldade desconhecida");
        expectInvalid(() -> new GameCharacter(0), "Vida inicial nula");
        expectInvalid(() -> character.takeDamage(-10), "Dano negativo");
        expectInvalid(() -> new ScoreRecord(null, 25), "Nome nulo");
        expectInvalid(() -> new ScoreRecord("", 25), "Nome vazio");
        expectInvalid(() -> new ScoreRecord("   ", 25), "Nome em branco");
        expectInvalid(() -> new ScoreRecord("Jogador 1", -10), "Pontuação negativa");
        System.out.println("Todos os testes do modelo passaram.");
    }

    private static void check(boolean passed, String description) {
        if (!passed) {
            throw new AssertionError(description);
        }
    }

    private static void expectInvalid(Runnable action, String description) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(description);
    }
}
