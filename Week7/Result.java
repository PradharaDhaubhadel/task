package Week7;


/**
 * Write a description of class Result here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Result
{
    int sub1_marks;
    int sub2_marks;
    int sub3_marks;
    
    public Result(int sub1, int sub2, int sub3){
        this.sub1_marks = sub1;
        this.sub2_marks = sub2;
        this.sub3_marks = sub3;
    
    }
    
    void marks(){
    int total = this.sub1_marks + this.sub2_marks + this.sub3_marks;
    System.out.println("Total Marks: "+total);
    double percentage = total/3 ;
    System.out.println("Percentage: "+(percentage));
    }
}