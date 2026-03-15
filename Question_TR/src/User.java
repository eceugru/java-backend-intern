public class User extends Person{
    public String userName;
    public String password;

    public User(int id, String firstName, String lastName,String userName, String password) {
        super(firstName, id, lastName);
        this.userName = userName;
        this.password = password;
    }

}
