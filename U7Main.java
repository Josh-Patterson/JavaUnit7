package unit7;

/*
Joshua Patterson
Java Programming BCIS 3332-20/21
Dr. Tyson
Eclipse
*/

public class U7Main 
{

	public static void main(String[] args) 
	{
        Team home = new Team("Tarleton", "Todd Whitten", "Stephenville", true);
        Team visitor = new Team("Southern Utah", "DeLane Fitzgerald", "Utah", false);

        new Scoreboard(home, visitor);
	}

}
