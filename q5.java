import java.util.Scanner;

/**
 * Write a description of class q5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q5
{
    public static void main(String[] args){
        String[] district = {"Morang","Kathmandu","Kaski","Sindhuli"};
        for( int i = 0; i < district.length; i++){
            System.out.println((i+1)+"."+district[i]);   
        }

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of districts");
        int a = input.nextInt();
        input.nextLine();

        String[] place = new String[a];
        System.out.println("Enter the name of districts");
        for(int i = 0; i < a; i++){
            place[i]= input.nextLine();
        }
        System.out.println("Updated Districts");
        for(int i = 0; i< place.length; i++){
            System.out.println((i+1) + "." + place[i]);
        }
    }
}