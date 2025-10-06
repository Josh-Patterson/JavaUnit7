package unit7;

import java.awt.Font;
import java.awt.GridLayout;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import java.text.DecimalFormat;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

@SuppressWarnings("serial")
class Scoreboard extends JFrame implements KeyListener, ActionListener 
{
    private Team homeTeam;
    private Team visitorTeam;
    
    private JLabel nullLabel;
    private JLabel homeLabel, visitorLabel, homeCityLabel, visitorCityLabel;
    private JLabel homeScoreLabel, visitorScoreLabel, homeTimeoutLabel, visitorTimeoutLabel, clockLabel;

    private Timer clockTimer;
    private int minutes = 15, seconds = 0;
    private boolean clockRunning = false;

    public Scoreboard(Team home, Team visitor) 
    {
        this.homeTeam = home;
        this.visitorTeam = visitor;

        setTitle("Football Scoreboard");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2));
        
        //Label creation
        
        //Null
        nullLabel = new JLabel("");

        //Team Names
        homeLabel = new JLabel(homeTeam.getName(), SwingConstants.CENTER);
        visitorLabel = new JLabel(visitorTeam.getName(), SwingConstants.CENTER);
        
        //City Names
        homeCityLabel = new JLabel(homeTeam.getHomeCity(), SwingConstants.CENTER);
        visitorCityLabel = new JLabel(visitorTeam.getHomeCity(), SwingConstants.CENTER);

        //Score
        homeScoreLabel = new JLabel("Score: " + homeTeam.getScore(), SwingConstants.CENTER);
        visitorScoreLabel = new JLabel("Score: " + visitorTeam.getScore(), SwingConstants.CENTER);
        
        //Timeouts
        homeTimeoutLabel = new JLabel("Timeouts: " + homeTeam.getTimeoutCount(), SwingConstants.CENTER);
        visitorTimeoutLabel = new JLabel("Timeouts: " + visitorTeam.getTimeoutCount(), SwingConstants.CENTER);

        // Clock
        clockLabel = new JLabel(formatTime(), SwingConstants.RIGHT);
        clockLabel.setFont(new Font("Arial", Font.BOLD, 36));
        
        
        // Fonts
        Font teamFont = new Font("Arial", Font.BOLD, 24);
        Font cityFont = new Font("Arial", Font.PLAIN, 18);
        Font infoFont = new Font("Arial", Font.BOLD, 20);

        homeLabel.setFont(teamFont);
        visitorLabel.setFont(teamFont);
        
        homeCityLabel.setFont(cityFont);
        visitorCityLabel.setFont(cityFont);
        
        homeScoreLabel.setFont(infoFont);
        visitorScoreLabel.setFont(infoFont);
        homeTimeoutLabel.setFont(infoFont);
        visitorTimeoutLabel.setFont(infoFont);
        
        //Formatting
        
        add(clockLabel);
        add(nullLabel);
        
        add(homeLabel);
        add(visitorLabel);
        
        add(homeCityLabel);
        add(visitorCityLabel);
        
        add(homeScoreLabel);
        add(visitorScoreLabel);
        
        add(homeTimeoutLabel);
        add(visitorTimeoutLabel);

        // Create timer (ticks every second)
        clockTimer = new Timer(1000, this);

        // Add key listener
        addKeyListener(this);
        setFocusable(true);
        setVisible(true);

        
    }

    // Clock Control
    @Override
    public void actionPerformed(ActionEvent e) 
    {
        if (e.getSource() == clockTimer && clockRunning)
        {
            if (minutes == 0 && seconds == 0)
            {
                clockTimer.stop();
                clockRunning = false;
                clockLabel.setText("00:00");
            }
            else
            {
                if (seconds == 0)
                {
                    --minutes;
                    seconds = 59;
                }
                else
                {
                    --seconds;
                }
                clockLabel.setText(formatTime());
            }
        }
    }

    private String formatTime() 
    {
        DecimalFormat df = new DecimalFormat("00");
        return df.format(minutes) + ":" + df.format(seconds);
    }

    private void updateDisplay() 
    {
        homeScoreLabel.setText("Score: " + homeTeam.getScore());
        visitorScoreLabel.setText("Score: " + visitorTeam.getScore());
        homeTimeoutLabel.setText("Timeouts: " + homeTeam.getTimeoutCount());
        visitorTimeoutLabel.setText("Timeouts: " + visitorTeam.getTimeoutCount());
        clockLabel.setText(formatTime());
    }

    //Keyboard controls
    @Override
    public void keyPressed(KeyEvent e) 
    {
        char key = e.getKeyChar();

        switch (key) 
        {
            //Home controls
            case '1': homeTeam.addPoints(7); break; //touchdown
            case '2': homeTeam.addPoints(3); break; //field goal
            case '3': homeTeam.useTimeout(); break; //timeout

            //Visitor controls
            case '8': visitorTeam.addPoints(7); break; //touchdown
            case '9': visitorTeam.addPoints(3); break; //field goal
            case '0': visitorTeam.useTimeout(); break; //timeout

            //Clock controls, space to start/stop
            case ' ':
                clockRunning = !clockRunning;
                if (clockRunning)
                	{clockTimer.start();}
                else
                	{clockTimer.stop();}
                break;
            // reset clock
            case 'r': 
                minutes = 15;
                seconds = 0;
                clockRunning = false;
                clockTimer.stop();
                break;
        }
        updateDisplay();
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
}