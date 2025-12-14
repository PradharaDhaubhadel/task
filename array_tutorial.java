
/**
 * Write a description of class array_tutorial here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class array_tutorial
{
    public static void main(String[] args){
        int[] age;
        age = new int[5];
        //last index = 5-1 = 4
        age[0] = 10;//assigning value
        age[1] = 20;
        age[3] = 30;
        age[4] = 50;
        
        //accessing value
        // can be done by using index
        
        System.out.println(age.length);
        
        int[] agr = {10,20,30,40,50};
        
        for (int i=0; i< agr.length; i++){
            System.out.println(agr[i]);
        }
        for (int i= (agr.length-1); i >= 0;i--){
            System.out.println(agr[i]);
        }
        
        //reverse agr, reverse value of array stored in another variable
        
        //int[] revAgr = new int[agr.length];
        
        
        //adition of values stored in array (elements of arraY)
        int sum = 0;
        for(int i = 0; i<agr.length; i++){
        sum = sum + agr[i];
        }
        System.out.println(sum);
        
        int mul = 1;
        for(int i = 0; i<agr.length; i++){
        mul = mul * agr[i];
        }
        System.out.println(mul);
        
        
        //2D array
        // row column
        /*
        int[][] matrix;
        matrix = new int[2][3];
        matrix[0][0] = 10;
        matrix[0][1] = 20;
        matrix[0][2] = 30;
        matrix[1][0] = 40;
        matrix[1][1] = 50;
        matrix[1][2] = 60;
        */
        
        int[][] matrix = { {1,2,3},{4,5,6},{7,8,9} };
        
        for(int i=0; i< matrix.length; i++)
        {
            System.out.println(matrix[i]);
            for(int j = 0; j< matrix[i].length; j++)//when we dont know column
            {
                System.out.println(matrix[j]);
            }
            System.out.println();
        }
        
        
        
    }    
}