import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class Material {
    public int id;
    public String name;
    public ArrayList<Integer> scores;
    public int release_year;
    public Category category;
    public int price;
    public String type; ///"movie" veya "book" değerlerinden birinin gönderileceğini varsayabilirsiniz.

    public Material(int id, String name, ArrayList<Integer> scores, int release_year, Category category, int price, String type) {
        this.id = id;
        this.name = name;
        this.scores = scores;
        this.release_year = release_year;
        this.category = category;
        this.price = price;
        this.type = type;
    }

    public void addScore(int score) {
        this.scores.add(score);
    }

    public double getAvgScore() {
        int sum = 0;
        for(int score : this.scores) {
            sum += score;
        }
        return (double) sum / this.scores.size();
    }

    public abstract String showDetails();

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
