package Week7;


/**
 * Write a description of class Laptop here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Laptop
{
    String Brand;
    int RAM;
    float price;
    
    //constructors --> used to intialize the objects
    public Laptop(String brnd, int ram, float price)
    {
        this.Brand = brnd;
        this.RAM = ram;
        this.price = price;
    }
    
    void details(){
     if(this.RAM> 8)
     {
         System.out.println("Brand: "+this.Brand); //this.Brand or Brand can be written
         System.out.println("RAM: "+this.RAM+"GB");
         System.out.println("Price: "+this.price);
     }   

    
    }
}