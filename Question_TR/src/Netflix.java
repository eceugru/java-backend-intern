import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public class Netflix {
    public ArrayList<Material> materials;
    public User credential;
    public Boolean isLogin = false; // başlangıç değeri false olacak ve bu değeri kullanıcıdan almanıza gerek yok.

    public Netflix(ArrayList<Material> materials) {
        this.materials = materials;
    }

    public void login(User user) {
        if(user.password.equals("12345") && user.userName.equals("rose_wilson")){
            this.isLogin = true;
            this.credential = user;
            System.out.println("Giriş başarılı! Hoş geldiniz");
        }
        else{
            this.isLogin = false;
            System.out.println("Giriş başarısız! Kullanıcı adı veya şifre hatalı.");
        }
    }

    public void addMovie(Movie m1){
        if (checkLogin()){
            this.materials.add(m1);
            System.out.println("Movie added");
        }else{
            System.out.println("You are not logged in");
        }
    }

    public void addBook(Book b1){
        if (checkLogin()){
            this.materials.add(b1);
            System.out.println("Book added");
        }else {
            System.out.println("You are not logged in");
        }
    }

    public void addMaterial(Material m1){
        if (checkLogin()){
            this.materials.add(m1);
            System.out.println("Material added");
        }else  {
            System.out.println("You are not logged in");
        }
    }

    // Material nesneleri arasında en yüksek ortalama skora sahip nesnenin bilgilerini ekranda gösteren fonksiyon
    public String getHighAvgScoreMaterial(){
        ArrayList<Double> highestScores = new ArrayList<>();
        materials.forEach(material -> {

            highestScores.add(material.getAvgScore());
        });
        // en yüksek değerin olduğu index
        double maxValue = Collections.max(highestScores);
        int maxValueIndex = highestScores.indexOf(maxValue);

        Material highScoreMaterial = materials.get(maxValueIndex);

        return highScoreMaterial.showDetails();
    }

    // En düşük ortalama skorlu filmin bilgilerini ekranda gösteren fonksiyon
    public String getLowAvgScoreMovie(){
        ArrayList<Material> movieMaterail = new ArrayList<>();
        ArrayList<Double> lowestScores = new ArrayList<>();
        materials.forEach(material -> {
            // movie material ait
            if (material.type.equalsIgnoreCase("movie")) {
                movieMaterail.add(material);
            }
        });
        // Ortalama hesaplaması
        movieMaterail.forEach(material -> {
            lowestScores.add(material.getAvgScore());
        });

        double minValue = Collections.min(lowestScores);
        int minValueIndex = lowestScores.indexOf(minValue);

        Material lowScoreMaterial = movieMaterail.get(minValueIndex);

        return lowScoreMaterial.showDetails();
    }

    // Bir category id değerini parametre olarak alıp netflix'in o kategorideki en pahalı materyalin bilgilerini ekranda gösteren fonksiyon
    public String getExpensiveMaterial(int categoryId){
        ArrayList<Material> categoryMaterial = new ArrayList<>();
        materials.forEach(material -> {
            if(material.category.id==categoryId){
                categoryMaterial.add(material);
            }
        });
        categoryMaterial.sort(Comparator.comparingInt(Material::getPrice));

        return categoryMaterial.getLast().showDetails();
    }

    // Bir kişinin id'sini parametre olarak alıp onun oynadığı tüm filmlerin bilgilerini ekranda gösteren fonksiyon
    public void getPlayMovie(int personId){
        ArrayList<Movie> movieMaterial = new ArrayList<>();
        materials.forEach(movie -> {
            if (movie.type.equalsIgnoreCase("movie")) {
                movieMaterial.add((Movie) movie);
            }
        });
        ArrayList<Movie> actedMovie = new ArrayList<>();
        movieMaterial.forEach(movie -> {
            movie.actors.forEach((actor) -> {
                if (actor.id==personId){
                    actedMovie.add(movie);
                }
            });
        });

        actedMovie.forEach(movie -> {
            System.out.println(movie.showDetails());
            System.out.println(" ");
        });
    }

    private boolean checkLogin(){
        if (!isLogin){
            System.out.println("Önce giriş yapmalısınız !");
            return false;
        }return true;
    }


}
