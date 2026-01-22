
import java.util.*;
class TacTacToe
{
    static String board[];
    static String turn;
    static String checkwinner()
    {
        for(int i=1;i<9;i++)
        {
            String line = null;
            switch(i)
            {
                case 1:
                    line = board[0]+board[1]+board[2];
                    break;
                case 2:
                    line = board[3]+board[4]+board[5];
                    break;
                case 3:
                    line = board[6]+board[7]+board[8];
                    break;
                case 4:
                    line = board[0]+board[3]+board[6];
                    break;
                case 5:
                    line = board[1]+board[4]+board[7];
                    break;
                case 6:
                    line = board[2]+board[5]+board[8];
                    break;
                case 7:
                    line = board[2]+board[4]+board[6];
                    break;
                case 8:
                    line = board[0]+board[4]+board[8];
                    break;
            }
            if(line.equals("XXX"))
            {
                return "X";
            }
            else if(line.equals("OOO"))
            {
                return "O";
            }
        }
        for(int i=0;i<9;i++)
        {
            if(Arrays.asList(board).contains(String.valueOf(i+1)))
            {
                break;
            }
            else if(i==8)
            {
              return "draw";
            }
        }
        System.out.println(turn+"'s turn ; Enter a Slot number to place "+turn+" in .");
            return null;
    }
    static void printboard()
    {
        System.out.println("|---|---|---|");
        System.out.println("| "+board[0]+" | "+board[1]+" | "+board[2]+" |");
        System.out.println("|-----------");
        System.out.println("| "+board[3]+" | "+board[4]+" | "+board[5]+" |");
        System.out.println("|-----------");
        System.out.println("| "+board[6]+" | "+board[7]+" | "+board[8]+" |");
        System.out.println("|-----------");
    }
    public static void main(String...args)
    {
         Scanner sc = new Scanner(System.in);
         board = new String[9];
         turn = "X";
         String winner=null;
         for(int i=0;i<9;i++)
         {
            board[i]=String.valueOf(i+1);
         }
         System.out.println("Welcome to 3 x 3 Tic-Tac-Toe game : ");
         printboard();
         System.out.println("X will play first. Enter a slot number to place X in:");
         while(winner==null)
         {
            int num;
            try
            {
                num = sc.nextInt();
                if(num<1||num>9)
                {
                    System.out.println("Invalid Choice ! Enter the Correct Slot Again : ");
                    continue;
                }
                if(board[num-1].equals(String.valueOf(num)))
                {
                    board[num-1]=turn;
                    printboard();
                    turn = (turn.equals("X")?"O":"X");
                    winner=checkwinner();
                }
                else
                {
                    System.out.println("The Slot is Already Taken ! Re-enter the Slot :");
                }
            }
            catch(InputMismatchException e)
            {
                System.out.println("Enter the Valid Input ! :");
                sc.nextLine();
            }
         }
        if(winner.equalsIgnoreCase("draw"))
        {
            System.out.println("Its a draw ! Thanks for PLaying ");
        }
        else{
            System.out.println("Congratulations !"+winner+"'s have Won ! Thanks for playing");
        }
    }
}