import java.util.*;
public class Computer extends Player
{
    /* the computer has a mind
    but which is random unlike an 
    input based mind of the mainPlayer
    */

    Random mind;

    Computer()
    {
        mind= new Random();
    }

    @Override
    public int takeInput()
    {
        int input = mind.nextInt(3);
        return input;

    }
    @Override
    public void decide()
    {
        currentChoice=takeInput();
    }


    
}
