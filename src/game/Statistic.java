package game;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Statistic implements Serializable {

    private static final long serialVersionUID = 1L;

    public double lastScore;
    public double bestScore;
    public int asteroidsDestroyed;
    public int numberOfGames;
    public int playTime;
    public int allScore;

    public Statistic() {
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream("stats.dat"))) {
            Statistic s = (Statistic) input.readObject();

            this.lastScore = s.lastScore;
            this.bestScore = s.bestScore;
            this.asteroidsDestroyed = s.asteroidsDestroyed;
            this.numberOfGames = s.numberOfGames;
            this.playTime = s.playTime;
            this.allScore = s.allScore;

        } catch (Exception e) {
            lastScore = 0;
            bestScore = 0;
            asteroidsDestroyed = 0;
            numberOfGames = 0;
            playTime = 0;
            allScore = 0;
        }
    }

    public void write() {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("stats.dat"))) {
            output.writeObject(this);
        } catch (Exception e) {
            System.out.println("Error writing file.");
            e.printStackTrace();
        }
    }
}