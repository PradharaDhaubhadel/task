package Week7;
import java.util.Scanner;


/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    int acc_num;
    String holder_name;
    float balance;
    
    public BankAccount(int num, String name, float balance){
        this.acc_num = num;
        this.holder_name = name;
        this.balance = balance;
    }
    void deposit(){
        System.out.println("\nAccount Number: "+this.acc_num);
        System.out.println("Account Name: "+this.holder_name);
        System.out.println("Balance: "+this.balance);
        
        Scanner input = new Scanner(System.in);
        System.out.println("\nDo you want to deposit money?");
        char b = input.next().charAt(0);
        if(b == 'Y' || b == 'y'){
        System.out.println("Enter the amount you want to deposit");
        float d = input.nextFloat();
        input.nextLine();
        
        this.balance += d;
        System.out.println("Balance: "+this.balance);
        }
        else{
            System.out.println();
        }
    }
    void withdraw(){
        Scanner ans = new Scanner(System.in);
        System.out.println("\nDo you want to withdraw money?(y/n)");
        char a = ans.next().charAt(0);
        if(a == 'Y' || a == 'y'){
            if( this.balance >= 1000){
                System.out.println("Enter the amount you want to withdraw");
                float amount = ans.nextFloat();
                System.out.println("Withdrawn Amount: "+amount);
                System.out.println("Balance: "+(this.balance - amount));
            }
            else{
                System.out.println("You have insufficient balance");
            }
        }
        else{
            System.out.println();
        }
        System.out.println("Thank you for visiting!!");
    }
}