public class Acessmodifer {
    public static void main(String args[]) {
        BanksAccount myAcc = new BanksAccount();
        myAcc.username = "nikhil";
        myAcc.setpas("abc8546");
        System.out.println(myAcc.username);

    }
}

class BanksAccount {
    public String username;
    private String password;

    void setpas(String newPassword) {
        password = newPassword;
    }
}