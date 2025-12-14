
/**
 * Write a description of class MiniBookCorner here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MiniBookCorner
{
    public static void main(String[] args){
        String[] category = {"Nepali","Fiction"};
        String[][] title = {{"Asahamati - 5"},{"Pashupati Prasad"}};
        double[][] price = {{750.0},{875.0}};
        
        for(int i=0; i<category.length; i++){
            String categories = category[i];
            String name = title[i][0];
            double cost = price[i][0];
            
            if(title[i][0] != null){
            System.out.println("\nCategory: "+categories);
            System.out.println("Title: "+name);
            System.out.println("Cost: Rs."+cost);
        }
    }
  }
}