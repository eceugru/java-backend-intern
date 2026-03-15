import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Person a1 = new Person("Jake",1, "wilson");
        Person a2 = new Person("Conner",2, "wilson");
        Person a3 = new Person("Joe",3, "wilson");
        Person a4 = new Person("Bob",4, "wilson");
        Person a5 = new Person("Jane",5, "wilson");
        Person a6 = new Person("Jack",6, "wilson");
        Person a7 = new Person("Robert",7, "wilson");
        Person a8 = new Person("David",8, "wilson");

        Category c1 = new Category(1,"11", "Tarih");
        Category c2 = new Category(2,"12", "Aksiyon");
        Category c3 = new Category(3,"13", "Macera");
        Category c4 = new Category(4,"14", "Romantik");
        Category c5 = new Category(5,"15", "Polisiye");
        Category c6 = new Category(6,"16", "Bilim Kurgu");
        Category c7 = new Category(7,"17", "Fantastik");
        Category c8 = new Category(8,"18", "Korku");

        ArrayList<Person> actorList1 = new ArrayList<>();
        actorList1.add(a1);
        actorList1.add(a2);
        actorList1.add(a3);
        actorList1.add(a4);

        ArrayList<Person> actorList2 = new ArrayList<>();
        actorList2.add(a1);
        actorList2.add(a5);
        actorList2.add(a6);
        actorList2.add(a7);
        actorList2.add(a3);

        ArrayList<Person> actorList3 = new ArrayList<>();
        actorList3.add(a1);
        actorList3.add(a5);
        actorList3.add(a2);
        actorList3.add(a3);
        actorList3.add(a4);
        actorList3.add(a6);

        Movie m1 = new Movie(1, "movie 1", new ArrayList<>(List.of(1,10,0,9,3,5,6,4)),2010,c1,100,"movie",actorList1, a8);
        Movie m2 = new Movie(2, "movie 2", new ArrayList<>(List.of(2,10,0,4,3,5,3,5)),2020,c1,300,"movie",actorList1, a8);
        Movie m3 = new Movie(3, "movie 3", new ArrayList<>(List.of(3,10,0,9,3,5,6,2)),2020,c1,900,"movie",actorList1, a8);
        Movie m4 = new Movie(4, "movie 4", new ArrayList<>(List.of(4,10,0,9,3,5,6,3)),2020,c5,400,"movie",actorList2, a8);
        Movie m5 = new Movie(5, "movie 5", new ArrayList<>(List.of(5,10,0,9,3,5,6,4)),2020,c5,600,"movie",actorList2, a8);
        Movie m6 = new Movie(6, "movie 6", new ArrayList<>(List.of(1,0,0,2,4,3,2,1,2)),2020,c5,700,"movie",actorList2, a8);
        Movie m7 = new Movie(7, "movie 7", new ArrayList<>(List.of(2,10,0,9,3,5,6,7)),2020,c5,5500,"movie",actorList2, a8);
        Movie m8 = new Movie(8, "movie 8", new ArrayList<>(List.of(7,10,0,9,3,5,6,6)),2020,c2,500,"movie",actorList3, a8);
        Movie m9 = new Movie(9, "movie 9", new ArrayList<>(List.of(8,10,0,9,3,5,6,7)),2020,c2,750,"movie",actorList3, a8);
        Movie m10 = new Movie(10, "movie 10", new ArrayList<>(List.of(10,10,9,9,9,9,9,8)),2020,c2,200,"movie",actorList3, a8);


        Book b1 = new Book(1,"Book 1", new ArrayList<>(List.of(1,0,0,9,4,5,6,4)), 2021, c1, 320, "book", 420, a1);
        Book b2 = new Book(2,"Book 2", new ArrayList<>(List.of(1,10,9,9,3,5,6,4)), 2021, c2, 420, "book", 420, a2);
        Book b3 = new Book(3,"Book 3", new ArrayList<>(List.of(6,10,0,9,3,5,6,4)), 2021, c3, 520, "book", 420, a3);
        Book b4 = new Book(4,"Book 4", new ArrayList<>(List.of(1,10,0,9,9,5,6,4)), 2021, c5, 5620, "book", 420, a4);
        Book b5 = new Book(5,"Book 5", new ArrayList<>(List.of(4,0,0,9,6,5,6,3)), 2021, c3, 120, "book", 420, a5);
        Book b6 = new Book(6,"Book 6", new ArrayList<>(List.of(1,0,0,9,5,5,6,4)), 2021, c6, 720, "book", 420, a6);
        Book b7 = new Book(7,"Book 7", new ArrayList<>(List.of(3,1,0,9,3,5,0,4)), 2021, c6, 220, "book", 420, a7);
        Book b8 = new Book(8,"Book 8", new ArrayList<>(List.of(1,1,0,9,2,5,6,4)), 2021, c7, 920, "book", 420, a7);
        Book b9 = new Book(9,"Book 9", new ArrayList<>(List.of(1,1,0,2,3,0,6,4)), 2021, c7, 420, "book", 420, a7);
        Book b10 = new Book(10,"Book 10", new ArrayList<>(List.of(10,10,10,10,10,10)), 2021, c7, 320, "book", 420, a4);


        User u1 = new User(1, "Rose", "Wilson","rose_wilson","12345");

        Netflix n1 = new Netflix(new ArrayList<>());

        System.out.println("--------------------------------");
        n1.login(u1);
        System.out.println("--------------------------------");
        n1.addBook(b1);
        n1.addBook(b2);
        n1.addBook(b3);
        n1.addBook(b4);
        n1.addBook(b5);
        n1.addBook(b6);
        n1.addBook(b7);
        n1.addBook(b8);
        n1.addBook(b9);
        n1.addBook(b10);
        System.out.println("--------------------------------");
        n1.addMovie(m1);
        n1.addMovie(m2);
        n1.addMovie(m3);
        n1.addMovie(m4);
        n1.addMovie(m5);
        n1.addMovie(m6);
        n1.addMovie(m7);
        n1.addMovie(m8);
        n1.addMovie(m9);
        n1.addMaterial(m10);
        System.out.println("-------------------------------------------------------------------------------------------------------------------");

        System.out.println("=== Material nesneleri arasında en yüksek ortalama skora sahip nesnenin bilgilerini ekranda gösteren fonksiyon ===");
        System.out.println(n1.getHighAvgScoreMaterial());
        System.out.println("-------------------------------------------------------------------------------------------------------------------");

        System.out.println("=== En düşük ortalama skorlu filmin bilgilerini ekranda gösteren fonksiyon ===");
        System.out.println(n1.getLowAvgScoreMovie());
        System.out.println("-------------------------------------------------------------------------------------------------------------------");

        System.out.println("=== Bir category id değerini parametre olarak alıp netflix'in o kategorideki en pahalı materyalin bilgilerini ekranda gösteren fonksiyon ===");
        System.out.println(n1.getExpensiveMaterial(5)); //Polisiye
        System.out.println("-------------------------------------------------------------------------------------------------------------------");

        System.out.println("==== Bir kişinin id'sini parametre olarak alıp onun oynadığı tüm filmlerin bilgilerini ekranda gösteren fonksiyon ====");
        n1.getPlayMovie(1);


    }
}