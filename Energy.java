import java.util.Scanner;
class Energy
{
    public static void main(String args[])
        {
            Scanner sc =new Scanner(System.in);
            System.out.println("Enter amount of water in kg : ");
            float m=sc.nextFloat();
            System.out.println("Enter initial temp : ");
            float ti=sc.nextFloat();
            System.out.println("Enter final temp : ");
            float tf=sc.nextFloat();
            System.out.println("Energy in Joules : "+m*(tf-ti)*4184);
            
        }
    
}