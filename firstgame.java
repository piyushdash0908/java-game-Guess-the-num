import java.util.*;
class Guesser
{
	int gnum;

	int guessnum ()
	{
		Scanner scan= new Scanner (System.in);
		System.out.println("Guess The Number: ");
		gnum=scan.nextInt();
		return gnum;
	}
}

class Player
{
	int pnum;

	int predictnum()
	{
		Scanner scan = new Scanner (System.in);
		pnum=scan.nextInt();
		return pnum;
	}
}

class Umpire
{
	int numfromP1;
	int numfromP2;
	int numfromP3;
	int numfromguess;

	void collectingnumfromguess()
	{
		Guesser guess= new Guesser ();
		numfromguess=guess.guessnum();
	}

	void collectingnumfromP()
	{
		Player P1=new Player();
		System.out.println("Enter The Number Player 1: ");
		numfromP1=P1.predictnum();

		Player P2=new Player();
		System.out.println("Enter The Number Player 2: ");
		numfromP2=P2.predictnum();

		Player P3=new Player();
		System.out.println("Enter The Number Player 3: ");
		numfromP3=P3.predictnum();
	}

	void compare()
	{
		if (numfromguess==numfromP1)
		{
			System.out.println("Congratulation Player 1 won the match");
		}

		else if (numfromguess==numfromP2)
		{
			System.out.println("Congratulation Player 2 won the match");
		}

		else if (numfromguess==numfromP3)
		{
			System.out.println("Congratulation Player 3 won the match");
		}
		else {
			System.out.println("Congratulation No Match Found !");
		}

	}
}
public class firstgame
{
	public static void main(String[] args) {
		Umpire u = new Umpire();
		u.collectingnumfromguess();
		u.collectingnumfromP();
		u.compare();
	}
}
