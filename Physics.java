import java.util.Scanner;
class Physics
{
    public static void main(String args[])
        {
            Scanner sc =new Scanner(System.in);
            System.out.println("Enter speed : ");
            float sp=sc.nextFloat();
            System.out.println("Enter acceleration : ");
            float ac=sc.nextFloat();
            System.out.println("Min runway length : "+(sp*sp)/(2*ac));
        }
}