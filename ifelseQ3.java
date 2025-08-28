import java.util.Scanner;
class Demo{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        int Num =scan.nextInt();
        //int Num=15;
        if(Num%3==0 && Num%5==0)
        {
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
    }
}