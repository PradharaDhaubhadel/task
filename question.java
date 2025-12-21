
/**
 * Write a description of class question here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question
{
    int age=20;
    
    public static void main(){
        int age = 21;
        question q1 = new question(); // instance variable lai static ma call so output 20
        System.out.println(q1.age);
        
        //Output = 20

    }
}