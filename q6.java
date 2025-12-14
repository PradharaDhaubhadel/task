
/**
 * Write a description of class q6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q6
{
    public static void main(String[] args){
        int[][] marks = {{80,75},{90,85}};
        System.out.println("\tEnglish\tNepali");
        System.out.println("Student1: "+marks[0][0]+"\t"+marks[0][1]);
        System.out.println("Student1: "+marks[1][0]+"\t"+marks[1][1]);
        
        int total1 = marks[0][0]+marks[0][1];
        int total2 = marks[1][0]+marks[1][1];
        
        System.out.println("Total for student1 =" +total1);
        System.out.println("Total for student2 =" +total2);
    }
}
