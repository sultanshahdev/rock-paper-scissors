public class RockPaperScissor
{
    String choices[]={"Rock","Paper","Scissors"};
    String playerNames[]={"Main Player", "Computer","No One Tie"};
    Player mainPlayer;
    Player computerPlayer;
    int[] scoreBoard;
    int winner;
    int numberOfRounds;
    public boolean newRoundPlayed;

    public RockPaperScissor()
    {
        newRoundPlayed=false;
        numberOfRounds=0;
        winner=3;
        mainPlayer=new Player();
        computerPlayer=new Computer();        
        scoreBoard=new int[2];
    }
    public void playRound()
    {
        newRoundPlayed();
        mainPlayer.decide();
        computerPlayer.decide();
        declareWinner();
        incrementRounds();
        updateScoreBoard();
    }

    public void newRoundPlayed()
    {
        this.newRoundPlayed=true;
    }

    public void updateScoreBoard()
    {
        if (newRoundPlayed)
        {
            if(winner==0)
            {
                incrementPlayerWins();
            }
            else if(winner==1)
            {
                incrementComputerWins();
            }
        }
        newRoundPlayed=false;
    }
    public void incrementPlayerWins()
    {
        scoreBoard[0]++;
    }

    public void incrementComputerWins()
    {
        scoreBoard[1]++;
    }

    public void incrementRounds()
    {
        numberOfRounds++;
    }

    public void declareWinner()
    {
        int playerChoice=mainPlayer.getCurrentChoice();

        int computerChoice=computerPlayer.getCurrentChoice();
     
        switch(playerChoice)
        {
            // rock
            case 0 :
            {   
                switch(computerChoice) 
                
                {
                    //rock (no-one wins) Tie!
                    case 0 : {winner=2;break;}
                    //paper (computer wins!)
                    case 1 : {winner=1;break;}
                    //scissors
                    case 2 :{winner=0;break;}
                }
                break;
            }
            //paper
            case 1 :
            {
                switch(computerChoice) 
                
                {
                    //rock (player wins) 
                    case 0 : {winner=0;break;}
                    //paper (no-one wins)
                    case 1 : {winner=2;break;}
                    //computer wins
                    case 2 :{winner=1;break;}
                }
                break;
            }
            //scissors
            case 2 :
            {
                  switch(computerChoice) 
                
                {
                    //rock (computer wins) 
                    case 0 : {winner=1;break;}
                    //paper (player wins)
                    case 1 : {winner=0;break;}
                    //no-one wins
                    case 2 :{winner=2;break;}
                }
                break;
            }
        }
        System.out.println("Your Choice *** " + valueOf(playerChoice)+ " ** " + playerChoice);
        System.out.println("Computer's Choice ***" + valueOf(computerChoice)+ " ** " + computerChoice);
        System.out.println("Winner is "+ playerNames[winner]+ 
        " ** " + winner);


    }

    public String valueOf(int choice)
    {
        return choices[choice];
    }
    public void gameStats()
    {
        System.out.println("Total Rounds Played ***** " + numberOfRounds );
        System.out.println("Total Computer Wins ***** " + scoreBoard[1]);
        System.out.println("Total Player Wins ***** " + scoreBoard[0]);
    }
}