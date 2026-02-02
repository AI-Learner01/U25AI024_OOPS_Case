import java.util.Scanner;
class Loops
{
    public static void main(String args[])
    {
        int i,j;
        for (i=1;i<=8;i++)
        {
            for (j=8-i;j!=0;j--)
                System.out.print(" \t");
            for (j=1;j<=i;j++)
                System.out.print("\t"+(int)Math.pow(2,j-1));
            for (j=i;j>1;j--)
                System.out.print("\t"+(int)Math.pow(2,j-2));
            System.out.print("\n");
        }

    }
}