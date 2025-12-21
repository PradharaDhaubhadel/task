package Week7;


/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{
    public static void main(String[] args){
        //className c1= new className();
        Student s1 = new Student();//default constructor
        
        s1.collegeId= "np01cp4s";
        s1.name = "Abc";
        s1.age = 22;
        s1.study(); // if s1 is studying
        
        System.out.println(s1.collegeId);
        System.out.println(s1.name);
        System.out.println(s1.age);
        
        Student s2 = new Student();
        
        s2.collegeId = "np01cp4a";
        s2.name = "Xyz";
        s2.age = 21;
        
        System.out.println(s2.collegeId);
        System.out.println(s2.name);
        System.out.println(s2.age);
        
        Student s3 = new Student();
        
        s3.collegeId =  "np01cp4p";
        s3.name = "Pradhara";
        s3.age = 18;
        
        System.out.println(s3.collegeId);
        System.out.println(s3.name);
        System.out.println(s3.age);
        
        
        House h1 = new House();
        h1.Location = "Taumadhi";
        h1.houseNum = 703;
        h1.houseColor = "White";
        h1.OwnerName = "Pradhara";
        h1.home();
        
        System.out.println(h1.Location);
        System.out.println(h1.houseNum);
        System.out.println(h1.houseColor);
        System.out.println(h1.OwnerName);
        
        //workshop
        //q1
        Book b1 = new Book();
        b1.title = "The Alchemist";
        b1.author = "Paulo Coelho";
        b1.price = 300f;
        
        System.out.println("Title: "+b1.title);
        System.out.println("Author: "+b1.author);
        System.out.println("Price: "+b1.price);
        
        Book b2 = new Book();
        b2.title = "Black Beauty";
        b2.author = "Anna Swell";
        b2.price = 275.16f;
        
        System.out.println("Title: "+b2.title);
        System.out.println("Author: "+b2.author);
        System.out.println("Price: "+b2.price);
        
        //q2
        Rectangle r1 = new Rectangle();
        r1.length = 4;
        r1.breadth = 6;
        System.out.println("Lenght: "+r1.length);
        System.out.println("Breadth: "+r1.breadth);
        r1.area();
        
        Rectangle r2 = new Rectangle();
        r2.length = 5;
        r2.breadth = 10;
        System.out.println("Lenght: "+r2.length);
        System.out.println("Breadth: "+r2.breadth);
        r2.area();
        
        //q3 //object comparison main method
        Employee e1 = new Employee();
        e1.id = 2;
        e1.name = "Abc";
        e1.salary = 30000f;
        System.out.println("ID: "+e1.id);
        System.out.println("Name: "+e1.name);
        System.out.println("Salary: "+e1.salary);
        
        Employee e2 = new Employee();
        e1.id = 3;
        e1.name = "Pmr";
        e1.salary = 70000f;
        System.out.println("ID: "+e2.id);
        System.out.println("Name: "+e2.name);
        System.out.println("Salary: "+e2.salary);
        
        Employee e3 = new Employee();
        e1.id = 4;
        e1.name = "Xyz";
        e1.salary = 50000f;
        System.out.println("ID: "+e3.id);
        System.out.println("Name: "+e3.name);
        System.out.println("Salary: "+e3.salary);
        
         if(e1.salary>e2.salary && e1.salary>e3.salary){
            e1.displayDetails();
         }
         else if(e2.salary>e3.salary && e3.salary>e1.salary){
            e2.displayDetails();
          }
          else{
              e3.displayDetails();
            }
            
        //q4
        Laptop l1 = new Laptop("LENOVO",16,72000f);
        Laptop l2 = new Laptop("HP",32,84000f);
        Laptop l3 = new Laptop("Dell",8,34000f);
        
        l1.details();
        l2.details();
        l3.details();
        
        //q5
        Mobile m1 = new Mobile("SAMSUNG",11000);
        Mobile m2 = new Mobile("OPPO",13000);
        Mobile m3 = new Mobile("Nokia",10000);
        m1.isAffordable();
        m2.isAffordable();
        m3.isAffordable();
        
        //q6
        Result re1 = new Result(90,88,85);
        Result re2 = new Result(85,90,86);
        re1.marks();
        re2.marks();
        
        //scenario
        BankAccount ba1 = new BankAccount(1101,"Abc Xyz",75000f);
        BankAccount ba2 = new BankAccount(1102,"Prm Abc",10000f);
        ba1.deposit();
        ba1.withdraw();
        ba2.deposit();
        ba2.withdraw();
        
    }
}
