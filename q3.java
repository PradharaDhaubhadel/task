import java.util.Scanner;

/**
 * Write a description of class q3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q3
{
    public static void main(String[] args){
    String[] name = {"Saroj","Sushant","Ujjwal","Rabina","Sandesh"};
    for (int i=0; i< name.length; i++){
            System.out.println(name[i]);
        }
    System.out.println(name[2]);
    name[4] = "Abc";
    System.out.println(name[4]);
    
    Scanner input = new Scanner(System.in);
    System.out.println("Enter the index for which you want to change data");
    int b = input.nextInt();
    input.nextLine();
    System.out.println("Enter a name");
    String a = input.nextLine();
    name[b] = a;
    System.out.println(name[b]);
    System.out.println("\n");
        for(int i=0; i< name.length; i++){
        System.out.println(name[i]);
        }
    }
}