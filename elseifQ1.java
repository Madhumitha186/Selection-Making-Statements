import java.util.Scanner;
class demo{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        int Score = scan.nextInt();
        if(Score>35 && Score<60)
        {
            System.out.println("Video Game");
        }
        else if(Score>60 && Score<90)
        {
            System.out.println("Iphone");
        }
        else if(Score>90)
        {
            System.out.println("MacBook Pro");

        }
    }
}