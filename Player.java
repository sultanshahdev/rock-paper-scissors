import java.util.Scanner;
public class Player {

    
    /*  a player can choose by his mind
        (we are the mind and in order to 
        tell him what to decide we have to giv him
        this input using a scanner object 
        (we are the mind at runtime)
    */
    private Scanner  mind;

    /* player  can choose by decide() funtion 
    0 is for Rock
    1 is for Paper
    2 is for Scissors
    */
    int currentChoice;

    public Player()
    {
        currentChoice=-1;
        mind = new Scanner(System.in);
    }

    /* A player can have an input from his mind (us)! */
    public int takeInput()
    {
        System.out.println("1(Rock) \n (2)Paper \n (3)Scissors");
        int choice= mind.nextInt();
        return choice;

    } 
    /* the player decides(we give him input) the 
        player changes its current choice
     */
    public void decide()
    {
        currentChoice=takeInput()-1;
    }

    /* to make sure the player has no choice in the start of a round */
    public void resetChoice()
    {
        this.currentChoice=-1;
    }

    

    public int getCurrentChoice()
    {
        return currentChoice;
    }
}
