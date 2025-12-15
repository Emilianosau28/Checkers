package edu.iastate.cs472.proj2;

/**
 * 
 * @author Emiliano Saucedo Goldschmied
 *
 */


/**
 * This class implements the Alpha-Beta pruning algorithm to find the best 
 * move at current state.
*/
public class AlphaBetaSearch extends AdversarialSearch {
	
	
	int depthMax = 3;
    /**
     * The input parameter legalMoves contains all the possible moves.
     * It contains four integers:  fromRow, fromCol, toRow, toCol
     * which represents a move from (fromRow, fromCol) to (toRow, toCol).
     * It also provides a utility method `isJump` to see whether this
     * move is a jump or a simple move.
     * 
     * Each legalMove in the input now contains a single move
     * or a sequence of jumps: (rows[0], cols[0]) -> (rows[1], cols[1]) ->
     * (rows[2], cols[2]).
     *
     * @param legalMoves All the legal moves for the agent at current step.
     */
    public CheckersMove makeMove(CheckersMove[] legalMoves) {
        // The checker board state can be obtained from this.board,
        // which is a int 2D array. The numbers in the `board` are
        // defined as
        // 0 - empty square,
        // 1 - red man
        // 2 - red king
        // 3 - black man
        // 4 - black king
    	
    	
    	
        //System.out.println(board);
        //System.out.println();

        // TODO 
        
        if( legalMoves == null || legalMoves.length == 0) {
        	return null;
        }
        
        CheckersData root = StateCopy(this.board);
        
        double alpha = Double.NEGATIVE_INFINITY;
        double beta = Double.POSITIVE_INFINITY;

        CheckersMove bestMove = legalMoves[0];
        
        double bestValue = Double.NEGATIVE_INFINITY;
        
        for (CheckersMove move : legalMoves) {
        	CheckersData nextState  = StateCopy(root);
        	nextState.makeMove(move);
        	
        	double value = MinVal(nextState, alpha, beta,depthMax - 1);
        	
        	if(value > bestValue) {
        		bestValue = value;
        		bestMove = move;
        	}
        	
        	alpha = Math.max(alpha, bestValue);
        }
        
        // Return the move for the current state.
        // Here, we simply return the first legal move for demonstration.
        return bestMove;
    }
    
    // TODO
    // Implement your helper methods here.
    
    public double MaxVal(CheckersData state, double alpha, double beta, int depth) {
    	//Only called when it is BLACKs turn?
//    	int[][]currBoard = state.board;
    	if(isTerminal(state)) {
    		return getUtility(state);
    	}
    	if(depth <= 0) {
    		return evaluation(state);
    	}
    	double v = Double.NEGATIVE_INFINITY;
    	
    	for(CheckersMove a: state.getLegalMoves(CheckersData.BLACK)) {
    		
    		CheckersData nextState = StateCopy(state);
    		nextState.makeMove(a);
    		
    		v = Math.max(v, MinVal(nextState,alpha, beta,depth-1));
    		
    		if (v >= beta) {
    			return v;
    		}
    		alpha = Math.max(alpha, v);
    		
    		//CheckersData result = new CheckersData(nextState.board);
    		
    	}
    	
    	return v;
    }
    
    public double MinVal(CheckersData s, double alpha, double beta,int depth) {
    	//Only called when it is REDs turn?
    	
    	if(isTerminal(s)) {
    		return getUtility(s);
    	}
    	if(depth <= 0) {
    		return evaluation(s);
    	}
    	
    	double v = Double.POSITIVE_INFINITY;
    	
    	for (CheckersMove a : s.getLegalMoves(CheckersData.RED)) {
    		
    		CheckersData nextState = StateCopy(s);
    		nextState.makeMove(a);
    		
    		v = Math.min(v, MaxVal(nextState,alpha,beta,depth-1));
    		
    		if( v <= alpha) {
    			return v;
    		}
    		beta = Math.min(beta, v);
    	}
    	
    	
    	return v;
    }
    
    
    
    //is the node terminal?
    public boolean isTerminal(CheckersData node) {
//    	 CheckersData state2 = (CheckersData) node;
//		 int[][]thisBoard = state2.board;
//		 
//		    boolean hasRed = false;
//		    boolean hasBlack = false;
//		 for(int i  = 0; i < 8; i++) {
//			 for(int j =0; j < 8; j++) {
//				 if(thisBoard[i][j] == 1 || thisBoard[i][j] == 2 ) {
//					 hasRed = true;
//				 }
//				 if(thisBoard[i][j] == 3 || thisBoard[i][j] == 4) {
//					 hasBlack = true;
//				 }
//			}
// 	}
//		 return(!hasRed || !hasBlack);
    	if((node.getLegalMoves(CheckersData.RED) != null) &&( node.getLegalMoves(CheckersData.RED).length > 0)) {
    	}
    	else {
    		return true;
    	}
    	if((node.getLegalMoves(CheckersData.BLACK) != null) &&( node.getLegalMoves(CheckersData.BLACK).length > 0)) {
    	}
    	else {
    		return true;
    	}
    	return false;
	 }
    
    public double getUtility(CheckersData state) {
    	
    	if(state.getLegalMoves(CheckersData.RED) == null || state.getLegalMoves(CheckersData.RED).length == 0) {
    		return 1.0;
		
    	}
    	if(state.getLegalMoves(CheckersData.BLACK) == null || state.getLegalMoves(CheckersData.BLACK).length == 0) {
    		return -1.0;
    	}
    	if((state.getLegalMoves(1) == null || state.getLegalMoves(1).length == 0) && (state.getLegalMoves(3) == null || state.getLegalMoves(3).length == 0)){
    		return 0.0;
    	}
    	return 0.0;
    }
    
    public int evaluation(CheckersData ssss) {
    	int[][]b = ssss.board;
//    	int blackmen = 0;
//    	int blackKings = 0;
//    	int redmen = 0;
//    	int redKings = 0;
//    	
//    	for(int row = 0; row < 8; row++) {
//    		for(int col = 0; col < 8; col++) {
//    			if(b[row][col] == CheckersData.BLACK) {
//    				blackmen ++;
//    			}
//    			else if(b[row][col] == CheckersData.BLACK_KING) {
//    				blackKings++;
//    			}
//    			else if(b[row][col] == CheckersData.RED) {
//    				redmen++;
//    			}
//    			else if(b[row][col] == CheckersData.RED_KING) {
//    				redKings++;
//    			}
//    		}
//    	}
    	
    	int heuristic = 0;
    	
    	if(ssss.getLegalMoves(3) != null && ssss.getLegalMoves(1) != null) {
    		heuristic = 20*(ssss.getLegalMoves(3).length - ssss.getLegalMoves(1).length);
    	}
    	else {
    		if(ssss.getLegalMoves(3) == null && ssss.getLegalMoves(1) != null) {
    			heuristic = 20*(0- ssss.getLegalMoves(1).length);
    		}
    		if(ssss.getLegalMoves(1) == null && ssss.getLegalMoves(3) != null) {
    			heuristic = 20*(ssss.getLegalMoves(3).length - 0);
    		}
    		if(ssss.getLegalMoves(1) == null && ssss.getLegalMoves(3) == null) {
    			heuristic = 0;
    		}
    	}
    	
    	return heuristic;
    	
    	
    }
    
    private CheckersData StateCopy(CheckersData board) {
    	int[][]boardcopy = new int[8][8];
    	for(int i = 0; i < 8; i++) {
    		for(int j = 0; j < 8; j++) {
    			boardcopy[i][j] = board.board[i][j];
    		}
    	}
    	 return new CheckersData(boardcopy);
    }
    
    
    
    
   }

    
    
    


