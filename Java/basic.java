package Java;

import java.util.Date;

public class basic {
    public static void main(String[] args) {
        // Primitive types
        int myAge = 30;
        long viewCount = 3_123_456_789L;
        float productPrice = 10.99F;
        char myDivision ='A';
        boolean isEligible = true; 
        
        System.out.println(myAge);
        System.out.println(viewCount);
        System.out.println(productPrice);
        System.out.println(myDivision);
        System.out.println(isEligible);

        //Non primitive or Refrence 
        Date now = new Date();        // Date : type , Now : Variable , new : operator , Date() : Class name 
        
        System.out.println(now);
        //now.getTime();                // access the method in that , getTime() : method 

    }
    
}
