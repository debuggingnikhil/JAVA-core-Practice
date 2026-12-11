public class Test {
    public static void main(String args[]) {
        Bankaccount b1 = new Bankaccount();
        b1.username = "nikhil";
        b1.showpassword();
        // b1.setpassword=12345
        System.out.println(b1.username);
    }
}

class Bankaccount {
    String username;
    String password = "abc866";

    // void setpassword(int newPassword) {
    // password = newPassword;
    void showpassword() {
        System.out.println(password);
    }

}
