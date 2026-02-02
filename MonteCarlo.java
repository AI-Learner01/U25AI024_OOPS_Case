import java.util.Random;
class MonteCarlo
{
    public static void main(String args[])
    {
        Random rad = new Random();
        int min = -1000;
        int max = 1000;
        int r1=0,r2=0,r3=0,r4=0;
        for (int i=1;i<=1000000;i++)
        {
            int x = rad.nextInt(max - min + 1) + min;
            int y = rad.nextInt(max - min + 1) + min;
            if (x<0)
                r1++;
            else if (x>0 && y<0)
                r4++;
            else if (x>0 && y>0 && x>y)
                r3++;
            else
                r2++;
        }
        System.out.println("Probability of 1 :"+(r1*1.0)/1000000);
        System.out.println("Probability of 2 :"+(r2*1.0)/1000000);
        System.out.println("Probability of 3 :"+(r3*1.0)/1000000);
        System.out.println("Probability of 4 :"+(r4*1.0)/1000000);
    }
}
