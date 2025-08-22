package Java;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Addition{
    
    // instance variables
    int a;
    int b;

    //1st method : accept values from user

    public void accept() throws NumberFormatException, IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter first number");
         a=Integer.parseInt(br.readLine());

        System.out.println("Enter second number");
         b=Integer.parseInt(br.readLine());

    }
    
    //2nd method : Calculation

    public int run(){

        // local variable
        int r = a + b;

        return r;

    }

    

    //3rd method : final block of code

    public void block(){

        System.out.println("Addition is :");
    }
}


public class demo1 {
    public static void main(String[] args) throws IOException{

        
        Addition add = new Addition();

        add.accept();
        int result= add.run();
        
        add.block();
        System.out.println(result);
        
        
    }
    
}
