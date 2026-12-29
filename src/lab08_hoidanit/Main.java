package lab08_hoidanit;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in);) {
            System.out.println("Nhập username: ");
            String username = sc.nextLine();
            System.out.println("Nhập password: ");
            String password = sc.nextLine();
            System.out.println("Nhập số dư ban đầu: ");
            double balance = sc.nextDouble();
            System.out.println("Nhập số tiền cần rút: ");
            double amount = sc.nextDouble();
            BankAccount ac = new BankAccount(username, password, balance);
            ac.withdraw(amount);
            System.out.println(ac.getBalance());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Giao dịch kết thúc.");
        }
    }
}
