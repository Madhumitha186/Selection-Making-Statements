import java.util.Scanner;
class Demo{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter your salary:");
        int Salary = scan.nextInt();

        System.out.println("Enter your Age:");
        int Age =scan.nextInt();
        if(Salary>=20000 || Age<25)
        {
            System.out.println("Eligible for loan");

            System.out.println("Enter your loan:");
            int loan =scan.nextInt();
            if (loan<=50000)
            {
                System.out.println("you are eligible for loan");
               
            }
             else
                {
                    System.out.println("MAX loan amount is 500000");
                }
            
            
        }
        else{
            System.out.println("No loan");
        }
    }
}