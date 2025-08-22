package Java;

import java.awt.*;
public class basic2 {
    public static void main(String[] args) {
    
    /** 
        // primitive

        byte a = 2;
        byte b = a;
        System.out.println(b);

        a = 3;
        System.out.println(b);
    **/

        //Refrence or non primitive 

        Point point1 = new Point(2, 3);
        Point point2 = point1;
        System.out.println(point2);

        System.out.println("After making change in a value of x the values are :");
                        // changing the value of x 
        point1.x=4;
        System.out.println(point2);      
    }
    
}
