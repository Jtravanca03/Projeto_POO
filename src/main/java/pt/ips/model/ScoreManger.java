
 package pt.ips.model;

public class ScoreManger {

    private static final String FILE_PATH = "scores.txt";
    private List<ScoreRecord> records;

    public ScoreManager() {
        this.records = new ArrayList<>();
        load();
    }

    public void load() {
        records.clear();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 2) {
                    String name = parts[0].trim();
                    int points = Integer.parseInt(parts[1].trim());
                    records.add(new ScoreRecord(name, points));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Erro ao carregar recordes: " + e.getMessage());
        }
    }

    public void save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (ScoreRecord record : records) {
                writer.write(record.getName() + ";" + record.getPoints());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao guardar recordes: " + e.getMessage());
        }
    }

    public void updateRecord(String name, int points) {
        for (ScoreRecord record : records) {
            if (record.getName().equalsIgnoreCase(name)) {
                if (points > record.getPoints()) {
                    record.setPoints(points);
                }
                save();
                return;
            }
        }

        records.add(new ScoreRecord(name, points));
        save();
    }

    public List<ScoreRecord> getRecords() {
        return records;
    }
    
}