import java.util.Scanner;


public class Nokia3310MenuSimulation{
public static void main(String [] args){
	Scanner input = new Scanner(System.in);

	String MainMenu = """
		Meun

	1 -> Phone book
	2 -> Messages
	3 -> Chat
	4 -> Call register
	5 -> Tones
	6 -> Settings 
	7 -> Call divert
	8 -> Games
	9 -> Calculator
	10 -> Reminders
	11 -> Clock
	12 -> Profiles
	13 -> Sim services

		""";

	System.out.println(MainMenu);
	int MainMeuninput = input.nextInt();

	switch(MainMeuninput){
	case 1 -> {System.out.println ("Phone book");
	
		String PhoneBook = """
			Phone Book

		1 -> Search 
		2 -> Service Nos.
		3 -> Add name
		4 -> Erase
		5 -> Edit
		6 -> Assign tone
		7 -> Send b'card
		8 -> Options
		9 -> Speed dials
		10 -> Voice tags
			""";

	System.out.println (PhoneBook);
	int PhoneBookinput = input.nextInt();

	switch(PhoneBookinput){
	case 8 -> {
		String Options = """
		Phone book Options

		1. Type of view
		2. Memory status
			""";

	System.out.println (Options);
}
	






}
} 
}










	


}
}




/*switch(UserInput){
	case 1 -> {System.out.println ("Phone book") ;}
	case 2 -> {System.out.println ("Messages") ;}
	case 3 -> {System.out.println ("Chat") ;}
	case 4 -> {System.out.println ("Call register") ;}
	case 5 -> {System.out.println ("Tones") ;}
	case 6 -> {System.out.println ("Settings") ;}
	case 7 -> {System.out.println ("Call divert") ;}
	case 8 -> {System.out.println ("Games") ;}
	case 9 -> {System.out.println ("Calculator") ;}
	case 10 -> {System.out.println ("Reminders") ;}
	case 11 -> {System.out.println ("Clock") ;}
	case 12 -> {System.out.println ("Profiles") ;}
	case 13 -> {System.out.println ("SIM services") ;}
	}*/
