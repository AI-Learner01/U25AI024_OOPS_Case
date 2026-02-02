import java.util.Scanner;
class AvgAccleration
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter initial velocity : ");
        float vi=sc.nextFloat();
        System.out.println("Enter final velocity : ");
        float vf=sc.nextFloat();
        System.out.println("Enter time span : ");
        float t=sc.nextFloat();
        System.out.println("Average Acceleration : "+(vi-vf)/t);
    }
}