package edu.iastate.cs472.proj2;


import java.util.ArrayList;

/**
 * Node type for the Monte Carlo search tree.
 */
public class MCNode<E>
{
  // TODO

	/**
	 * We need:
	 * parent, child links
	 * 
	 */
	
	MCNode<E> parent = null;
	ArrayList<MCNode<E>> children = new ArrayList<>(); //instead of: MCNode<E> child = null;
	E state;
	CheckersMove move;
	int whoseTurn;
	
	double wins;
	double plays;
	// Keep this off for now: Boolean fullyExplored = false;
	ArrayList<CheckersMove> potentialMoves = new ArrayList<CheckersMove>();
	boolean BlackWin = false;
	boolean RedWin = false;
	
	public MCNode(E state, CheckersMove move, MCNode<E> parent, ArrayList<CheckersMove> legalMoves, int whoseTurn){
		this.state = state;
        this.move = move;
        this.parent = parent;
        this.whoseTurn = whoseTurn;
        this.potentialMoves = new ArrayList<>(legalMoves);
        this.plays = 0.0;
        this.wins = 0.0;
		
	}
	
	public boolean isFullyExplored() {
        return potentialMoves.isEmpty();
    }
	 public boolean IsAleaf() {
	        return children.isEmpty();
	 }
	 public boolean isTerminal() {
		 
		 if(state == null) {
			 return true;
		 }
		 CheckersMove[] movesCurrent = ((CheckersData) state).getLegalMoves(whoseTurn);
		    if (movesCurrent == null || movesCurrent.length == 0) {

		    	int opponent;

		    	if (whoseTurn == CheckersData.RED || whoseTurn == CheckersData.RED_KING) {
		    	    opponent = CheckersData.BLACK;
		    	} else {
		    	    opponent = CheckersData.RED;
		    	}

		        CheckersMove[] movesOpp = ((CheckersData) state).getLegalMoves(opponent);

		        return true;
		    }
		 
		 CheckersData state2 = (CheckersData) state;
		 int[][]thisBoard = state2.board;
		 
		    boolean hasRed = false;
		    boolean hasBlack = false;
		 for(int i  = 0; i < 8; i++) {
			 for(int j =0; j < 8; j++) {
				 if(thisBoard[i][j] == 1 || thisBoard[i][j] == 2 ) {
					 hasRed = true;
				 }
				 if(thisBoard[i][j] == 3 || thisBoard[i][j] == 4) {
					 hasBlack = true;
				 }
			}
 	
		}
		 return(!hasRed || !hasBlack);
		 
	 }
}
		
