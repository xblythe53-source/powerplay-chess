import java.util.List;

public class Shield implements Powerup
{
    private Piece target;
    private int turnsLeft;

    public String getName()
    {
        return "Shield";
    }

    public String getDescription()
    {
        return "Pick one of your pieces. It can't be captured on your opponent's next turn.";
    }

    public boolean canActivate(Game game, Position pos)
    {
        Piece piece = game.getBoard().getPiece(pos);
        return piece != null && piece.getColor() == game.getCurrentPlayer().getColor();
    }

    public void activate(Game game, Position pos)
    {
        target = game.getBoard().getPiece(pos);
        turnsLeft = 2;
    }

    public List<Move> modifyMoves(Piece piece, List<Move> moves, Board board)
    {
        return moves;
    }

    public boolean blocksCapture(Piece piece)
    {
        return piece == target && turnsLeft > 0;
    }

    public boolean isExpired()
    {
        return turnsLeft <= 0;
    }

    public void onTurnEnd()
    {
        if (turnsLeft > 0)
        {
            turnsLeft--;
        }
    }

    public Piece getTarget()
    {
        return target;
    }

    public int getTurnsLeft()
    {
        return turnsLeft;
    }

    public void restore(Piece target, int turnsLeft)
    {
        this.target = target;
        this.turnsLeft = turnsLeft;
    }
}
