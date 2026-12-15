

public class Demo
{
    public static void main(String [] args)
    {
        int nums[][]=new int[3][3];

        for(int a[]:nums)
        {
           for(int b:a)
           {
            b=(int)(Math.random()*10);
            System.out.print(b);
           }
           System.out.println();
           System.out.println("changes done");
        }
        /// in branch
    }
}