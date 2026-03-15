import java.util.ArrayList;
import java.util.stream.Collectors;

public class Movie extends Material{

    public ArrayList<Person> actors;
    public Person director;

    public Movie(int id, String name, ArrayList<Integer> scores, int release_year, Category category, int price, String type, ArrayList<Person> actors, Person director) {
        super(id, name, scores, release_year, category, price, type);
        this.actors = actors;
        this.director = director;
    }

    public void addActor(Person actor){
        this.actors.add(actor);
    }

    @Override
    public String showDetails() {
        String actorNames = actors.stream()
                .map(Person::toString)
                .collect(Collectors.joining(", "));
        return "Movie{" +
                "actors=" + actorNames +
                ", director=" + director +
                ", id=" + id +
                ", name='" + name + '\'' +
                ", scores=" + scores +
                ", release_year=" + release_year +
                ", category=" + category.categoryName +
                ", price=" + price +
                ", type='" + type + '\'' +
                '}';
    }
}
