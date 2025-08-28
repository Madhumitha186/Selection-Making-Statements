import java.util.Scanner;
class demo{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        int Income =scan.nextInt();
        if(Income>7000)
        {
            System.out.println("Scholarship is available");
        }
        else{
            System.out.println("Not eligible for Scholarship");
        }
    }
}