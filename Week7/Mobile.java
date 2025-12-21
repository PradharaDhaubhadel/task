package Week7;


/**
 * Write a description of class Mobile here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Mobile
{
    String brand;
    float price;
    
    public Mobile(String Brand, float Price){
        this.brand = Brand;
        this.price = Price;
    }
    
    void isAffordable(){
        if(this.price < 20000){
            System.out.println("Brand: "+this.brand);
            System.out.println("Price: "+this.price);
        }
    }
}