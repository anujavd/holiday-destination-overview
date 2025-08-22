package Java;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;

public class first {

    public static void main(String[] args) throws NumberFormatException, IOException {
        //display int , float,string,char,boolean value on screen

        int a = 5;
        System.out.println("Number is :" +a);

        float b = 2.8f;
        System.out.println("Float number is :"+b);

        char n = 'A';
        System.out.println("Char is :"+n);

        String t ="Anuja";
        System.out.println("String is :"+t);

        boolean m = true;
        System.out.println("Boolean type is :"+m);

        //user define values
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter a number :");
        int d= Integer.parseInt(br.readLine());

        System.out.println("Enter a Float :");
        float f=Float.parseFloat(br.readLine());

        System.out.println("Enter a String :");
        String s= (br.readLine());
    }
    
}
