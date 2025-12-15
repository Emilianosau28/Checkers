package edu.iastate.cs472.proj2;
import java.util.ArrayList;
import java.util.Random;
import java.util.random.*;


/**
 * 
 * @author Emiliano Saucedo Goldschmied
 *
 */

/**
 * This class implements the Monte Carlo tree search method to find the best
 * move at the current state.
 */
public class MonteCarloTreeSearch extends AdversarialSearch {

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
        // which is an 2D array of the following integers defined below:
    	// 
        // 0 - empty square,
        // 1 - red man
        // 2 - red king
        // 3 - black man
        // 4 - black king
        System.out.println(board);
        System.out.println();

        // TODO 
        
        // Return the move for the current state.
        // Here, we simply return the first legal move for demonstration.
        CheckersData copiedState = StateCopy(board);
        ArrayList<CheckersMove>moves = new ArrayList<>();
        if(legalMoves == null || legalMoves.length == 0) {
        	return null;
        }
        
        for(CheckersMove m:legalMoves) {
        	moves.add(m);
        }
        
        int who = CheckersData.BLACK;
        
        
        MCNode<CheckersData> root = new MCNode<>(
                copiedState,    
                null,          
                null,         
                moves,     
                who     
        );
        
        for(int i  = 0; i < 200; i++) {
        	//I wanna call selection/expansion, simulation, back-prop
        	MCNode<CheckersData> selectedNode = selection(root);
        	
        	double winner = simulation(selectedNode);
        	
        	backpropagation(selectedNode, winner);
        	
        }
        
        /*
         * Now, I want to find the best move based off of MCTS results
         */
        MCNode<CheckersData> bestChild = null;
        
        double mostPlays = 0.0;
        
        for (MCNode<CheckersData> child : root.children) {
        	if (child.plays > mostPlays) {
        		mostPlays = child.plays;
        		bestChild = child;
        	}
        }
        
        if(bestChild == null) {
        	return legalMoves[0];
        }
        
        
        return bestChild.move;
    }
    
    // TODO
    // 
    // Implement your helper methods here. They include at least the methods for selection,  
    // expansion, simulation, and back-propagation. 
    // 
    // For representation of the search tree, you are suggested (but limited) to use a 
    // child-sibling tree already implemented in the two classes CSTree and CSNode (which  
    // you may feel free to modify).  If you decide not to use the child-sibling tree, simply 
    // remove these two classes.
    // 
    
    private void backpropagation(MCNode<CheckersData> node, double res) {
    	
    	while(node != null) {
    		node.plays += 1;
    		
    		if(res == 0.5) {
    			node.wins += 0.5;
    		}
    		else if(res == 1.0) {
    			if(node.whoseTurn == CheckersData.BLACK) {
    				node.wins += 1.0;
    			}
    			
    		}
    		else if(res == 0.0) {
    			if(node.whoseTurn == CheckersData.RED) {
    				node.wins += 1.0;
    			}
    		}
    		node = node.parent;
    	}
    	
    }
    
    private double simulation(MCNode<CheckersData> node){
    	/**
    	 * from node continue to randomly select moves for each player until a terminal node is reached
    	 * from there return who won and then proceed to call backpropagate method
    	 */
    	CheckersData copiedState = StateCopy(node.state);
    	int turn = node.whoseTurn;
    	
    	
    	//Keeping track of moves and keeping a bound of a max num moves
    	int max = 400;
    	int NumMoves = 0;
    	int winner;
    	
    	Random rand  =  new Random();
    	
    	//I dont think we really need to use IsTerminal at all
//    	while(!node.IsAleaf()) {	
    	// or try this :
    	while(true) {
    		
    		
    		CheckersMove[] legalMovesForTurn = copiedState.getLegalMoves(turn);
    		
    		
    		//this might do the logic for the isTerminal 
    		if(legalMovesForTurn == null|| legalMovesForTurn.length == 0) {
    			if(turn == CheckersData.BLACK) {		
    				winner = CheckersData.RED;
    			}
    			else {
    				winner = CheckersData.BLACK; 
    			}
    			
    			if(winner == CheckersData.BLACK) {
    				return 1.0;
    			}
    			else {
    				return 0.0;
    			}
    		}
    		
    		if (NumMoves >= max) {
	            return 0.5;
	        }
    		int randIndex = rand.nextInt(legalMovesForTurn.length);
    		CheckersMove randMove = legalMovesForTurn[randIndex];
    		
    		copiedState.makeMove(randMove);
    		NumMoves++;
    		
    		if (turn == CheckersData.RED) {
	            turn = CheckersData.BLACK;
	        } else {
	            turn = CheckersData.RED;
	        }
    			
    	}

    	
    }
    //end of simulation algorithm
    
    
    private MCNode<CheckersData>selection(MCNode<CheckersData> root) {
    	//UCB = U(n)/N(n) + C X sqrt(log N(parent(n)/ N(n))
    	double C = Math.sqrt(2);
    	//double childWins= 0.0;
    	//double parentN = root.plays;
    	
    	
    	
    	MCNode<CheckersData> currentPos = root;
    	MCNode<CheckersData> bestChild = null;
    	if(currentPos.isTerminal()) { //or IsAleaf?
    		return currentPos;
    	}
    	else {
    		 if(!currentPos.isFullyExplored()) {
    	            return Expansion(currentPos);
    	        }

//    		if(currentPos.isFullyExplored()) {
    		 
    		 double childWins = Double.NEGATIVE_INFINITY;
    		 double parentN = currentPos.plays; 
    			
    			for(MCNode<CheckersData> child: currentPos.children) {
    				 // If a child has never been visited we explore it
    				 if (child.plays == 0) {
    		                return child;
    		            }
    				double UCBchild = (child.wins/child.plays) + C * (Math.sqrt(Math.log(parentN) / child.plays));
    				if(UCBchild > childWins) {
    					bestChild = child;
    					childWins = UCBchild;
    				}
    			}
    			
    			return selection(bestChild);
//    		}
    		
    		
    	}
    	
    }
    
    
    
    private MCNode<CheckersData> Expansion(MCNode<CheckersData> parent) {
    	
    	
    	//edge cases
    	if(parent.isFullyExplored()) {
    		return parent; //should we return null?
    	}
    	
    	//I believe montecarlo expands at random
    	Random random = new Random();
        int randomIndex = random.nextInt(parent.potentialMoves.size());
        CheckersMove move_to_make = parent.potentialMoves.remove(randomIndex);  
    	
    	CheckersData copyTheState = StateCopy(parent.state);
    	
    	copyTheState.makeMove(move_to_make);
    	
    	
    	int next;
    	if (parent.whoseTurn == CheckersData.RED) {
    	        next = CheckersData.BLACK;
    	} 
    	else {
    	        next = CheckersData.RED;
    	}
    	
    	
    	//Legal moves for the next child
    	CheckersMove[] legalsNext = copyTheState.getLegalMoves(next);
        ArrayList<CheckersMove> legalListNext = new ArrayList<>();
        if (legalsNext != null) {
            for (CheckersMove moves : legalsNext) {
                legalListNext.add(moves);
            }
        }
        
        MCNode<CheckersData> Child  = new MCNode<CheckersData>(copyTheState, move_to_make, parent,legalListNext, next);
        
        
        parent.children.add(Child);
        return Child;
    }
    
    
    //Copy the state 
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
