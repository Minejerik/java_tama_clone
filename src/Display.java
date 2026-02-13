public abstract class Display {

    public Game game;

    public Display(Game gameGiven){
        game = gameGiven;
    }

    public abstract void startGame();
}
