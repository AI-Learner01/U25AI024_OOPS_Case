import java.util.Scanner;
class Geometry
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter r1's center x-,y- coordinates ,width,height");
        float x1=sc.nextFloat();
        float y1=sc.nextFloat();
        float w1=sc.nextFloat();
        float h1=sc.nextFloat();
        System.out.println("Enter r2's center x-,y- coordinates ,width,height");
        float x2=sc.nextFloat();
        float y2=sc.nextFloat();
        float w2=sc.nextFloat();
        float h2=sc.nextFloat();
        float l1=x1-(w1/2);
        float r1=x1+(w1/2);
        float u1=y1+(h1/2);
        float d1=y1-(h1/2);

        float l2=x2-(w2/2);
        float r2=x2+(w2/2);
        float u2=y2+(h2/2);
        float d2=y2-(h2/2);
        
        float[] ar1={l2,r2};
        float[] ar2={u2,d2};
        int count=0;
        for (int i=0;i<2;i++)
        {
            for (int j=0;j<2;j++)
            {
                if (ar2[j]<=u1 && ar2[j]>=d1 && ar1[i]>=l1 && ar1[i]<=r1)
                {
                    count++;
                }
            }
        }
        if (count==4)
            System.out.println("r2 is inside r1");
        else if (count>0)
            System.out.println("r2 overlaps r1");
        else 
            System.out.println("r2 does not overlap r1");
    }
}