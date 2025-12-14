import java.util.Scanner;

/**
 * Write a description of class q4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q4
{
    public static void main(String[] args){
    
        int[] marks = {10,20,30,40,50};
        for (int i=0; i< marks.length; i++){
            System.out.println(marks[i]);
        }
        
        int sum = 0;
        for(int i = 0; i<marks.length; i++){
        sum = sum + marks[i];
        }
        System.out.println(sum);
    
        int avg = sum / marks.length;
        System.out.println(avg);
        
        int lowest = marks[0];
        int highest = marks[0];
        
        for(int i = 0; i< marks.length; i++){
            if(marks[i] > highest) {
                highest = marks[i];
            }
            else if(marks[i] < lowest){
                lowest = marks[i];
            }
    }
    System.out.println("highest score is" +highest);
    System.out.println("lowest score is" +lowest);
    
    Scanner input = new Scanner(System.in);
    System.out.println("Enter the number of subjects");
    int l = input.nextInt();
    System.out.println("Enter the score");
    
    int[] score = new int[l];
        for(int i = 0; i < score.length; i++){
            score[i]= input.nextInt();
            input.nextLine();
            System.out.println(score[i]);
        }
    
}
}