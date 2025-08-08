import java.util.*;
class numbergen
{
    int count;
    numbergen()
    {
        count=10;
    }
    void main()
    {
        System.out.println("Welcome to number game");
        numbergen obj=new numbergen();
        int a = (int)(Math.random() * (99 - 1 + 1)) + 1;
        System.out.println("total points =10 after each attempt a point is reduced");
        obj.guess(a);
    }
    void guess(int ac)
    {
        Scanner sc=new Scanner(System.in);
        int a=ac;
        System.out.println("enter a number from 1 to 99, you have only 3 lives");
        boolean y=false;
        for(int i=1;i<=3;i++)
        {
            System.out.println("Guess the number");
            int b=sc.nextInt();
            if(b==a)
            {
              y=true;
              break;
            }
            else if((a-5)<=b && (a+5)>=b)
            {                System.out.println("Very close");
            }
            else if((a-10)<=b && (a+10)>=b)
            System.out.println("Close");
            else
            System.out.println("Try again");
        }
        if(y==true)
        {
        System.out.println("You win");
        System.out.println("Points = " + count);
        }
        else
        {
            System.out.println("out of lives, to play again say \"yes\"");
            String play=sc.next();
            if(play.equals("yes"))
            {
            count--;
            System.out.println("Points left="+count);
            guess(a);
            }
            else
            System.out.println("Well tried");
        }
    }
}