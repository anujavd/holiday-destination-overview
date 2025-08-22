package Java;

class add{

   
    public int addnum(int n1 , int n2){

        int r = n1 + n2;
        return r;
    }

    public void print(){

        System.out.println("Addition is :");
   }
}



public class oops {
    public static void main(String[] args) {

        int num1= 2;
        int num2= 4;

        add aa = new add();

        int result = aa.addnum(num1 , num2);
        
        aa.print();
        System.out.println(result);
       
        

    }
    
}


