import java.util.Scanner;

class Program346
{
    public static int Summation(int Arr[])
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }

        return iSum;
    }

    public static int Average(int Arr[])
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }

        return (iSum / Arr.length);
    }

    public static void main(String A[])
    {
        int iCnt = 0, iSize = 0, iRet = 0;
        float fRet = 0.0f;
        int ptr[] = null;
        Scanner scanner = null;

        scanner = new Scanner(System.in);

        System.out.println("Enter the number of Elements : ");
        iSize = scanner.nextInt();

        //Step 1 : Allocate the Memory
        ptr = new int[iSize];

        //Step 2 : Use the Memory
        System.out.println("Enter the Elements : ");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            ptr[iCnt] = scanner.nextInt();
        }

        System.out.println("Elements of the Array are : ");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            System.out.println(ptr[iCnt]);
        }

        iRet = Summation(ptr);
        fRet = Average(ptr);
        System.out.println("Addition is : "+iRet);
        System.out.println("Average is : "+fRet);

        //Step 3 : Deallocate the Memory
        scanner = null;
        ptr = null;

        System.gc();
    }
}