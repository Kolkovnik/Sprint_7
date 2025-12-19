package POJO;

public class Courier {
    private String login;
    private String password;
    private String firstName;
    private Integer id;

    public Courier() {
    }

    public String getLogin() {
        return login;
    }

    public String setLogin(String login) {
        this.login = login;
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String setPassword(String password) {
        this.password = password;
        return password;
    }

    public String getFirstName() {
        return firstName;
    }

    public String setFirstName(String firstName) {
        this.firstName = firstName;
        return firstName;
    }

    public Integer getId() {
        return id;
    }

    public Integer setId(Integer id) {
        this.id = id;
        return id;
    }
}