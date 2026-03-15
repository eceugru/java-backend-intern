import java.util.ArrayList;

public class Book extends Material{
    public Person writer;
    public int numberOfPages;

    public Book(int id, String name, ArrayList<Integer> scores, int release_year, Category category, int price, String type, int numberOfPages, Person writer) {
        super(id, name, scores, release_year, category, price, type);
        this.writer = writer;
        this.numberOfPages = numberOfPages;

    }

    public void setWriter(Person newWriter) {
        this.writer = newWriter;
    }

    @Override
    public String showDetails(){
        return "Book{" +
                "type='" + type + '\'' +
                ", price=" + price +
                ", category=" + category.categoryName +
                ", release_year=" + release_year +
                ", scores=" + scores +
                ", name='" + name + '\'' +
                ", id=" + id +
                ", numberOfPages=" + numberOfPages +
                ", writer=" + writer +
                '}';
    }
}
