import java.util.Scanner;
class BMI
{
    public static void main(String args[])
        {
            Scanner sc =new Scanner(System.in);
            System.out.println("Enter weight in pounds : ");
            float w=sc.nextFloat();
            System.out.println("Enter height in inches : ");
            float h=sc.nextFloat();
            System.out.println("BMI : "+(w*0.45359237)/Math.pow((h*0.0254),2));
        }
}