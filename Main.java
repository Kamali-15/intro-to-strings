import java.util.Scanner;
class StringFun{
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);

   

    System.out.print("Enter the string: ");
    
    String Original = sc.nextLine();

    System.out.print("Original String: "+Original);

    String Reverse = new StringBuilder(Original).reverse().toString();
    System.out.print("Reversed String: "+ Reverse);

    System.out.print("Concantinated String: " +" "+Original +" " + "("+Reverse+")");

   }

}