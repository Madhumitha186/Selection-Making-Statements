import java.util.Scanner;
class Score{
    public static void main(String args[])
    {
        int Score=90;
        if(Score<50)
        {
            System.out.println("You need to improve");
        }
        else if (Score>=50 && Score<=70)
        {
            System.out.println("Good job!");
        }
        else
        {
            System.out.println("Excellent performance!");
        }
     
    }
}