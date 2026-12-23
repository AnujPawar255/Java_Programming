import java.util.Scanner;

class Program65
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);
        int iValue = 0;

        Iteration iteration = new Iteration();

        System.out.println("Enter the Frequency : ");
        iValue = scanner.nextInt();

        iteration.Display(iValue);

    }
}

class Iteration
{
    public static void Display(int iNo)
    {
        int iCnt = 0;

        for(iCnt = iNo; iCnt >= 1; iCnt--)
        {
            System.out.println("-------------");
            System.out.println(iCnt + " Jay Ganesh...");
            System.out.println("-------------");
        }
    }
}