import java.util.Scanner;

public class Practice2 extends  Exception{
    public static void main(String[] args) {
        int a=10;
        int b=0;

        try{
            int c=a/b;
            System.out.println(c);


       } catch (ArithmeticException e) {
            System.out.println(e.getMessage());

            try{
                String name="Ankit";
                int x=Integer.parseInt(name);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
       }


    }
}
