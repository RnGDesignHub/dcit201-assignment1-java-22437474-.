// Name: Emmanuel Ameyaw | Student ID: 22437474 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0207654321", "5678");
        System.out.println("Valid deposit: " + ama.deposit(6000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer: " + ama.transfer(kojo, 1000, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 50, "1234"));
        System.out.println("Transfer to null wallet: " + ama.transfer(null, 50, "1234"));
        System.out.println("Over-balance withdrawal: " + ama.withdraw(10000, "1234"));
        System.out.println("Daily-limit withdrawal: " + ama.withdraw(4001, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Wrong old PIN change: " + ama.changePin("1234", "1111"));
        try { new MoMoWallet("Invalid", "123", "1234"); } catch (IllegalArgumentException ex) { System.out.println("Invalid phone caught: " + ex.getMessage()); }
        System.out.println(ama); System.out.println(kojo);
    }
}
