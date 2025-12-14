import java.util.Scanner;

/**
 * Write a description of class q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q7
{
    public static void main(String[] args){
        String[][] name = new String[2][3];

        
        name[0][0] = "Abc";
        name[0][1] = "Xyz";
        name[0][2] = "Prm";
        
        for (int i = 0; i < name.length; i++){
            for (int j =0; j <name[i].length; j++){
                if (name[i][j] == null){
                    System.out.print(" Empty ");
                }
                else{
                System.out.print("  "+name[i][j]+"  ");
            }
        }
        System.out.println();
    }
}
}