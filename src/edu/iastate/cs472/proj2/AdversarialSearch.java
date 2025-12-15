package edu.iastate.cs472.proj2;
import java.util.Arrays;
/**
 * 
 * @author Emiliano Saucedo Goldschmied 
 *
 */

/**
 * This class is to be extended by the classes AlphaBetaSearch and MonteCarloTreeSearch.
 */
public abstract class AdversarialSearch {
    protected CheckersData board;

    // An instance of this class will be created in the Checkers.Board
    // It would be better to keep the default constructor.

    protected void setCheckersData(CheckersData board) {
        this.board = board;
    }
    
    /** 
     * 
     * @return an array of valid moves
     */
    protected CheckersMove[] legalMoves() {
    	// TODO
    	CheckersMove[] red = board.getLegalMoves(1);
    	CheckersMove[] black = board.getLegalMoves(3);
    	CheckersMove[] all = new CheckersMove[red.length+ black.length];
    	
    	for(int i = 0; i < red.length; i++) {
    		all[i] = red[i];
    	}
    	for(int i = 0; i < black.length; i++) {
    		all[i+red.length] = black[i];
    	}
    	return all;
    
    }
    /**
     * Return a move returned from either the alpha-beta search or the Monte Carlo tree search.
     * 
     * @param legalMoves
     * @return CheckersMove 
     */
    public abstract CheckersMove makeMove(CheckersMove[] legalMoves);

}

