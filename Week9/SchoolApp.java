package Week9;


/**
 * Write a description of class SchoolApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SchoolApp
{
    public static void main(String[] args){
        Teacher p1 = new Teacher(201,"Abc",45000d,"Maths",12000d);
        Staff p2 = new Staff(101,"Xyz",0,8,1500d);
        Person.collegeName = "Islington College";
        
        p1.teacherDetails();
        p2.staffDetails();
        
        System.out.println("School Name: "+Person.collegeName); 
        
        
    }
}