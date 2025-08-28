import java.util.Scanner;
class demo{
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
        int Num=scan.nextInt();
        if(Num%2==0)
        {
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
}