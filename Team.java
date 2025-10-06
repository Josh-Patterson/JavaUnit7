package unit7;

public class Team 
{
	private String name;
    private String coachName;
    private String homeCity;
    private boolean homeStatus;
    private int score;
    private int timeoutCount;

    // Constructor
    public Team(String name, String coachName, String homeCity, boolean homeStatus) 
    {
        this.name = name;
        this.coachName = coachName;
        this.homeCity = homeCity;
        this.homeStatus = homeStatus;
        this.score = 0;
        this.timeoutCount = 3;
    }

    // Getters
    public String getName()
    	{return name;}
    
    public String getCoachName()
    	{return coachName;}
    
    public String getHomeCity()
    	{return homeCity;}
    
    public boolean isHomeTeam()
    	{return homeStatus;}
    
    public int getScore()
    	{return score;}
    
    public int getTimeoutCount()
    	{return timeoutCount;}

    
    // Setters
    public void setName(String name)
    	{this.name = name;}
    
    public void setCoachName(String coachName)
    	{this.coachName = coachName;}
    
    public void setHomeCity(String homeCity)
    	{this.homeCity = homeCity;}
    
    public void setHomeStatus(boolean homeStatus)
    	{this.homeStatus = homeStatus;}
    
    public void setScore(int score)
    	{this.score = score;}
    
    public void setTimeoutCount(int timeoutCount)
    	{this.timeoutCount = timeoutCount;}

    // Functions
    public void addPoints(int points)
    	{this.score += points;}
    
    public void useTimeout() 
    {
        if (timeoutCount > 0) 
        	{--timeoutCount;}
    }
    
}
