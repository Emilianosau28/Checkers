package edu.iastate.cs472.proj2;

import java.util.ArrayList;
import java.util.Arrays;
import edu.iastate.cs472.proj2.CheckersMove;
import java.util.List;
import java.util.Collections;
/**
 * An object of this class holds data about a game of checkers.
 * It knows what kind of piece is on each square of the checkerboard.
 * Note that RED moves "up" the board (i.e. row number decreases)
 * while BLACK moves "down" the board (i.e. row number increases).
 * Methods are provided to return lists of available legal moves.
 */
public class CheckersData {

  /*  The following constants represent the possible contents of a square
      on the board.  The constants RED and BLACK also represent players
      in the game. */

    static final int
            EMPTY = 0,
            RED = 1,
            RED_KING = 2,
            BLACK = 3,
            BLACK_KING = 4;


    int[][] board;  // board[r][c] is the contents of row r, column c.


    /**
     * Constructor.  Create the board and set it up for a new game.
     */
    CheckersData() {
        board = new int[8][8];
        setUpGame();
    }
    
    /*
     * Create constructor based on board, the provided board should be 
     * made possible by creator.
     */
    CheckersData(int[][] TestBoard){
    	board = TestBoard;
    }

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_YELLOW = "\u001B[33m";

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < board.length; i++) {
            int[] row = board[i];
            sb.append(8 - i).append(" ");
            for (int n : row) {
                if (n == 0) {
                    sb.append(" ");
                } else if (n == 1) {
                    sb.append(ANSI_RED + "R" + ANSI_RESET);
                } else if (n == 2) {
                    sb.append(ANSI_RED + "K" + ANSI_RESET);
                } else if (n == 3) {
                    sb.append(ANSI_YELLOW + "B" + ANSI_RESET);
                } else if (n == 4) {
                    sb.append(ANSI_YELLOW + "K" + ANSI_RESET);
                }
                sb.append(" ");
            }
            sb.append(System.lineSeparator());
        }
        sb.append("  a b c d e f g h");

        return sb.toString();
    }

    /**
     * Set up the board with checkers in position for the beginning
     * of a game.  Note that checkers can only be found in squares
     * that satisfy  row % 2 == col % 2.  At the start of the game,
     * all such squares in the first three rows contain black squares
     * and all such squares in the last three rows contain red squares.
     */
    void setUpGame() {
        // TODO
    	// 
    	// Set up the board with pieces BLACK, RED, and EMPTY
    	for(int i = 0; i <= 7; i++) {
    		for(int j = 0; j <= 7; j++) {
    			if(i < 3) {
    				if(i %2 == 0 && j % 2 == 0) {
    					board[i][j] = BLACK;
    				}
    				else if(i %2 != 0 && j % 2 != 0) {
    					board[i][j] = BLACK;
    				}
    				else {
    					board[i][j] = EMPTY;
    				}
    				
    			}
    			else if( i > 4) {
    				if(i %2 == 0 && j % 2 == 0) {
    					board[i][j] = RED;
    				}
    				else if(i %2 != 0 && j % 2 != 0) {
    					board[i][j] = RED;
    				}
    				else {
    					board[i][j] = EMPTY;
    				}
    				
    			}
    			else {
    					board[i][j] = EMPTY;
    				}
    			}
    	}
    }


    /**
     * Return the contents of the square in the specified row and column.
     */
    int pieceAt(int row, int col) {
        return board[row][col];
    }


    /**
     * Make the specified move.  It is assumed that move
     * is non-null and that the move it represents is legal.
     *
     * Make a single move or a sequence of jumps
     * recorded in rows and cols.
     *
     */
    void makeMove(CheckersMove move) {
        int l = move.rows.size();
        for(int i = 0; i < l-1; i++)
            makeMove(move.rows.get(i), move.cols.get(i), move.rows.get(i+1), move.cols.get(i+1));
    }


    /**
     * Make the move from (fromRow,fromCol) to (toRow,toCol).  It is
     * assumed that this move is legal.  If the move is a jump, the
     * jumped piece is removed from the board.  If a piece moves to
     * the last row on the enemy's side of the board, the
     * piece becomes a king.
     *
     * @param fromRow row index of the from square
     * @param fromCol column index of the from square
     * @param toRow   row index of the to square
     * @param toCol   column index of the to square
     */
    void makeMove(int fromRow, int fromCol, int toRow, int toCol) {
        // TODO
    	// 
    	// Update the board for the given move. You need to take care of the following situations:
        // 1. move the piece from (fromRow,fromCol) to (toRow,toCol)
        // 2. if this move is a jump, remove the captured piece
        // 3. if the piece moves into the kings row on the enemy's side of the board, crowned it as a king
    	int Player = board[fromRow][fromCol];
    	
    	board[toRow][toCol] = Player;
		board[fromRow][fromCol] = EMPTY;
    	if(Math.abs(fromRow-toRow) == 2 && Math.abs(fromCol-toCol) == 2) {


    		int capturedRow = (fromRow + toRow) / 2;
            int capturedCol = (fromCol + toCol) / 2;
            board[capturedRow][capturedCol] = EMPTY;
  	}
    	
    	if(Player == RED && toRow == 0) {
    		board[toRow][toCol] = RED_KING;
    	}
    	if(Player == BLACK && toRow == 7) {
    		board[toRow][toCol] = BLACK_KING;
    	}
    }

   

    
    /**
     * Return an array containing all the legal CheckersMoves
     * for the specified player on the current board.  If the player
     * has no legal moves, null is returned.  The value of player
     * should be one of the constants RED or BLACK; if not, null
     * is returned.  If the returned value is non-null, it consists
     * entirely of jump moves or entirely of regular moves, since
     * if the player can jump, only jumps are legal moves.
     *
     * @param player color of the player, RED or BLACK (or their kings)
     */
    CheckersMove[] getLegalMoves(int player) {
        // TODO
        ArrayList<CheckersMove> moves = new ArrayList<CheckersMove>();
        ArrayList<CheckersMove> jump_moves = new ArrayList<CheckersMove>();
        Boolean isEmpty = true;
        Boolean jumpers = false;

        // make sure its the right player
        if (player != RED && player != RED_KING && player != BLACK && player != BLACK_KING) {
            return null;
        }

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                int piece = board[row][col];
                if ((player == RED || player == RED_KING) && (piece == RED || piece == RED_KING)) {

                    CheckersMove[] possibleMoves = getLegalJumpsFrom(piece, row, col);
                    if (possibleMoves != null && possibleMoves.length > 0) {
                        Collections.addAll(jump_moves, possibleMoves);
                        jumpers = true;
                    }

                } else if ((player == BLACK || player == BLACK_KING) && (piece == BLACK || piece == BLACK_KING)) {

                    CheckersMove[] possibleMoves = getLegalJumpsFrom(piece, row, col);
                    if (possibleMoves != null && possibleMoves.length > 0) {
                        Collections.addAll(jump_moves, possibleMoves);
                        jumpers = true;
                    }
                }
            }
        }

        if (jump_moves.size() > 0) {
            CheckersMove[] returnJump = jump_moves.toArray(new CheckersMove[jump_moves.size()]);
            return returnJump;
        }


        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                int piece = board[row][col];

                if ((player == RED || player == RED_KING) && (piece == RED || piece == RED_KING)) {
                    int playerRow = row;
                    int playerCol = col;

                    if (piece == RED) {
                        // RED man: moves "up" (row - 1), diagonals
                        int newRow = playerRow - 1;
                        if (newRow >= 0) {
                            if (playerCol - 1 >= 0 && board[newRow][playerCol - 1] == EMPTY) {
                                moves.add(new CheckersMove(playerRow, playerCol, newRow, playerCol - 1));
                            }
                            if (playerCol + 1 < 8 && board[newRow][playerCol + 1] == EMPTY) {
                                moves.add(new CheckersMove(playerRow, playerCol, newRow, playerCol + 1));
                            }
                        }
                    } else { 
                        // RED_KING: can move in all four diagonal directions by 1
                        int newRow, newCol;

                        // up-left
                        newRow = playerRow - 1;
                        newCol = playerCol - 1;
                        if (newRow >= 0 && newCol >= 0 && board[newRow][newCol] == EMPTY) {
                            moves.add(new CheckersMove(playerRow, playerCol, newRow, newCol));
                        }

                        // up-right
                        newRow = playerRow - 1;
                        newCol = playerCol + 1;
                        if (newRow >= 0 && newCol < 8 && board[newRow][newCol] == EMPTY) {
                            moves.add(new CheckersMove(playerRow, playerCol, newRow, newCol));
                        }

                        // down-left
                        newRow = playerRow + 1;
                        newCol = playerCol - 1;
                        if (newRow < 8 && newCol >= 0 && board[newRow][newCol] == EMPTY) {
                            moves.add(new CheckersMove(playerRow, playerCol, newRow, newCol));
                        }

                        // down-right
                        newRow = playerRow + 1;
                        newCol = playerCol + 1;
                        if (newRow < 8 && newCol < 8 && board[newRow][newCol] == EMPTY) {
                            moves.add(new CheckersMove(playerRow, playerCol, newRow, newCol));
                        }
                    }

                } else if ((player == BLACK || player == BLACK_KING) && (piece == BLACK || piece == BLACK_KING)) {
                    int playerRow = row;
                    int playerCol = col;

                    if (piece == BLACK) {
                        // BLACK man: moves "down" (row + 1), diagonals
                        int newRow = playerRow + 1;
                        if (newRow < 8) {
                            if (playerCol - 1 >= 0 && board[newRow][playerCol - 1] == EMPTY) {
                                moves.add(new CheckersMove(playerRow, playerCol, newRow, playerCol - 1));
                            }
                            if (playerCol + 1 < 8 && board[newRow][playerCol + 1] == EMPTY) {
                                moves.add(new CheckersMove(playerRow, playerCol, newRow, playerCol + 1));
                            }
                        }
                    } else {
                        // BLACK_KING: can move in all four diagonal directions by 1
                        int newRow, newCol;

                        // up-left
                        newRow = playerRow - 1;
                        newCol = playerCol - 1;
                        if (newRow >= 0 && newCol >= 0 && board[newRow][newCol] == EMPTY) {
                            moves.add(new CheckersMove(playerRow, playerCol, newRow, newCol));
                        }

                        // up-right
                        newRow = playerRow - 1;
                        newCol = playerCol + 1;
                        if (newRow >= 0 && newCol < 8 && board[newRow][newCol] == EMPTY) {
                            moves.add(new CheckersMove(playerRow, playerCol, newRow, newCol));
                        }

                        // down-left
                        newRow = playerRow + 1;
                        newCol = playerCol - 1;
                        if (newRow < 8 && newCol >= 0 && board[newRow][newCol] == EMPTY) {
                            moves.add(new CheckersMove(playerRow, playerCol, newRow, newCol));
                        }

                        // down-right
                        newRow = playerRow + 1;
                        newCol = playerCol + 1;
                        if (newRow < 8 && newCol < 8 && board[newRow][newCol] == EMPTY) {
                            moves.add(new CheckersMove(playerRow, playerCol, newRow, newCol));
                        }
                    }
                }
            }
        }

        if (jump_moves.size() == 0 && moves.size() == 0) {
            return null;
        } else if (jump_moves.size() > 0) {
            CheckersMove[] returnJump = jump_moves.toArray(new CheckersMove[jump_moves.size()]);
            return returnJump;
        } else {
            CheckersMove[] returnmoves = new CheckersMove[moves.size()];
            for (int i = 0; i < moves.size(); i++) {
                returnmoves[i] = moves.get(i);
            }
            return returnmoves;
        }
    }
    // End of getLegalMoves method.

    


    /**
     * Return a list of the legal jumps that the specified player can
     * make starting from the specified row and column.  If no such
     * jumps are possible, null is returned.  The logic is similar
     * to the logic of the getLegalMoves() method.
     *
     * Note that each CheckerMove may contain multiple jumps. 
     * Each move returned in the array represents a sequence of jumps 
     * until no further jump is allowed.
     *
     * @param player The player of the current jump, either RED or BLACK.
     * @param row    row index of the start square.
     * @param col    col index of the start square.
     */
    

        // TODO
        /**
         * Make sure to handle cases where player can jump given outer or inner columns
         * and make sure it returns the right array of jump moves and right array of
         * checkers moves.
         *
         * We perform a DFS/BFS over jump sequences: StartingJumps is a queue/stack
         * of partial jump paths (CheckersMove), and we extend them as long as more
         * jumps are possible.
         */

    	CheckersMove[] getLegalJumpsFrom(int player, int row, int col) {

    	    int initR = row;
    	    int initC = col;
    	      int[][] directions;
    	    ArrayList<CheckersMove> jumps = new ArrayList<CheckersMove>();

    	    ArrayList<CheckersMove> StartingJumps = getInitialJumps(player, initR, initC);
    	    if (StartingJumps == null || StartingJumps.size() == 0) {
    	        return null;
    	    }
    	    while (StartingJumps.size() > 0) {

    	        CheckersMove checkedMove = StartingJumps.remove(0);

    	        int FurthesetRow = checkedMove.rows.size();
    	        int RowVal = checkedMove.rows.get(FurthesetRow - 1);
    	        int FurthestCol = checkedMove.cols.size();
    	        int ColVal = checkedMove.cols.get(FurthestCol - 1);

    	        boolean extended = false;   

 

    	        if (player == BLACK) {
    	            directions = new int[][] { {+1, -1}, {+1, +1} };
    	        } else if (player == RED) {
    	            directions = new int[][] { {-1, -1}, {-1, +1} };
    	        } else if (player == BLACK_KING) {
    	            directions = new int[][] { {+1, -1}, {+1, +1}, {-1, -1}, {-1, +1} };
    	        } else { 
    	            directions = new int[][] { {-1, -1}, {-1, +1}, {+1, -1}, {+1, +1} };
    	        }

    	        for (int i = 0; i < directions.length; i++) {
    	            int directionR = directions[i][0];
    	            int directionC = directions[i][1];

    	            int midRow  = RowVal + directionR;
    	            int midCol  = ColVal + directionC;
    	            int newRow  = RowVal + 2 * directionR;
    	            int newCol  = ColVal + 2 * directionC;

    	            if (midRow < 0 || midRow >= 8 || midCol < 0 || midCol >= 8) {
    	                continue;
    	            }
    	            if (newRow < 0 || newRow >= 8 || newCol < 0 || newCol >= 8) {
    	                continue;
    	            }

    	            int midPiece = board[midRow][midCol];
    	            int JumpToPiece = board[newRow][newCol];

    	            boolean enemy = false;
    	            if (player == BLACK || player == BLACK_KING) {
    	                if (midPiece == RED || midPiece == RED_KING) {
    	                    enemy = true;
    	                }
    	            } else { 
    	                if (midPiece == BLACK || midPiece == BLACK_KING) {
    	                    enemy = true;
    	                }
    	            }

    	            if (!enemy || JumpToPiece != EMPTY) {
    	                continue;
    	            }

    	            if (Visited(checkedMove, newRow, newCol)) {
    	                continue;
    	            }

    	            extended = true;

    	            // For the first extension, we can reuse checkedMove.
    	            // For additional directions, we clone it to branch.
    	            CheckersMove newPath;

    	            if (i == 0) {
    	                newPath = checkedMove;
    	            } else {
    	                newPath = checkedMove.clone();
    	            }

    	            newPath.addMove(newRow, newCol);
    	            StartingJumps.add(0, newPath);
    	        }

    	        // If no more extensions were possible, this is a finished jump sequence
    	        if (!extended) {
    	            jumps.add(checkedMove);
    	        }
    	    }

    	    if (jumps.size() == 0) {
    	        return null;
    	    }

    	    CheckersMove[] Final = new CheckersMove[jumps.size()];
    	    for (int i = 0; i < jumps.size(); i++) {
    	        Final[i] = jumps.get(i);
    	    }
    	    return Final;
    	}



    
    /*
     * Create helper method that checks if we can jump left and or right, then it returns which way we can move, and
     * maybe also make the movements as well? index 0 is left index 1 right from perspective of player.
     */
    Boolean[] LeftOrRight(CheckersMove currentPos, int CurrentRow, int CurrentCol, int playerType) {
    	Boolean[]list = new Boolean[4];
    	//Forward-left
    	list[0] = false;
    	//Forward-right
    	list[1] = false;
    	//Backward-left
    	list[2] = false;
    	//Backward-right
    	list[3] = false;

    	
    
    if(playerType == BLACK) {
    	if(CurrentRow >=0 && CurrentRow+2 < 8){
    	//LEFT jump for BLACK man
    		if(CurrentCol - 2 >= 0 && CurrentCol < 8) {
    	if((board[CurrentRow+1][CurrentCol-1] == RED || board[CurrentRow + 1][CurrentCol -1]== RED_KING) && board[CurrentRow+2][CurrentCol-2] == EMPTY) {
    		list[0] = true;
    	}
    		}
    	//RIGHT JUMP for BLACK man
    		if(CurrentCol + 2 < 8 && CurrentCol >=0) {
    	if((board[CurrentRow+1][CurrentCol+1]== RED || board[CurrentRow +1][CurrentCol+1]== RED_KING) && board[CurrentRow+2][CurrentCol +2] == EMPTY) {
    		list[1] = true;
    	}
    	}
    }
    }
    else if (playerType == RED ) {
        // LEFT jump for RED man
    if((CurrentRow-2 >= 0 && CurrentRow < 8)) {
    	if(CurrentCol - 2 >= 0 && CurrentCol < 8) {
        if ((board[CurrentRow-1][CurrentCol-1] == BLACK || board[CurrentRow-1][CurrentCol-1] == BLACK_KING) &&
            board[CurrentRow-2][CurrentCol-2] == EMPTY) {
            list[0] = true;
        }
    	}
    

        // RIGHT jump for RED man
        if (CurrentCol + 2 < 8 && CurrentCol >=0) {
            if((board[CurrentRow-1][CurrentCol+1] == BLACK || board[CurrentRow-1][CurrentCol+1] == BLACK_KING) &&
            board[CurrentRow-2][CurrentCol+2] == EMPTY) {
            list[1] = true;
        }
        }
    }
    }
    
    else if(playerType == BLACK_KING || playerType == RED_KING) {
    	if(playerType == BLACK_KING) {
    		//Forward left 
    		if(CurrentRow >= 0 && CurrentRow + 2 < 8 && CurrentCol >= 0 && CurrentCol + 2 < 8) {
    			if((board[CurrentRow+1][CurrentCol +1] == RED || board[CurrentRow+1][CurrentCol+1] == RED_KING)&&(board[CurrentRow+2][CurrentCol+2] == EMPTY)){
    				list[1] = true;
    			}
    		}
    		//Forward right
    		if (CurrentRow >= 0 && CurrentRow + 2 < 8 && CurrentCol - 2 >= 0 && CurrentCol < 8) {
                if ((board[CurrentRow+1][CurrentCol-1] == RED || board[CurrentRow+1][CurrentCol-1] == RED_KING) && board[CurrentRow+2][CurrentCol-2] == EMPTY) {
                    list[0] = true;   
                }
            }
    		//Backward-left
    		if (CurrentRow - 2 >= 0 && CurrentRow < 8 && CurrentCol - 2 >= 0 && CurrentCol < 8) {
                if ((board[CurrentRow-1][CurrentCol-1] == RED ||  board[CurrentRow-1][CurrentCol-1] == RED_KING) && board[CurrentRow-2][CurrentCol-2] == EMPTY) {

                    list[3] = true;  
                }
            }
    		//bacward-right
    		if (CurrentRow - 2 >= 0 && CurrentRow < 8 && CurrentCol >= 0 && CurrentCol + 2 < 8) {
                if ((board[CurrentRow-1][CurrentCol+1] == RED || board[CurrentRow-1][CurrentCol+1] == RED_KING) && board[CurrentRow-2][CurrentCol+2] == EMPTY) {

                    list[2] = true;   
                }
            }
    		
    		
    	}
    	else { // RED KING
    		//backward RIGHT
    		if (CurrentRow >= 0 && CurrentRow + 2 < 8 && CurrentCol >= 0 && CurrentCol + 2 < 8) {
                if ((board[CurrentRow+1][CurrentCol+1] == BLACK || board[CurrentRow+1][CurrentCol+1] == BLACK_KING) && board[CurrentRow+2][CurrentCol+2] == EMPTY) {

                    list[3] = true; 
                }
            }
    		//backward LEFT
            if (CurrentRow >= 0 && CurrentRow + 2 < 8 &&
                    CurrentCol - 2 >= 0 && CurrentCol < 8) { 
                if ((board[CurrentRow+1][CurrentCol-1] == BLACK ||board[CurrentRow+1][CurrentCol-1] == BLACK_KING) &&board[CurrentRow+2][CurrentCol-2] == EMPTY) {

                    list[2] = true;  
                }
            }
            //forward LEFT
            if (CurrentRow - 2 >= 0 && CurrentRow < 8 && CurrentCol - 2 >= 0 && CurrentCol < 8) {
                if ((board[CurrentRow-1][CurrentCol-1] == BLACK || board[CurrentRow-1][CurrentCol-1] == BLACK_KING) &&board[CurrentRow-2][CurrentCol-2] == EMPTY) {

                    list[0] = true;   
                }
            }
            //forward RIGHT
            if (CurrentRow - 2 >= 0 && CurrentRow < 8 && CurrentCol >= 0 && CurrentCol + 2 < 8) {
                if ((board[CurrentRow-1][CurrentCol+1] == BLACK || board[CurrentRow-1][CurrentCol+1] == BLACK_KING) &&board[CurrentRow-2][CurrentCol+2] == EMPTY) {

                    list[1] = true;   
                }
            }
            
    	}
    	
    }
    return list;
    	
    }
    
    /*
     * Why not just make this an arraylist? Then we can easily remove from the very beginning?
     * helper method
     */

    ArrayList<CheckersMove> getInitialJumps(int player, int row, int col) {
        ArrayList<CheckersMove> StartingMoves = new ArrayList<>();

        boolean blackSide = (player == BLACK || player == BLACK_KING);
        boolean redSide   = (player == RED   || player == RED_KING);

        // No piece or wrong side: no jumps
        if (!blackSide && !redSide) {
            return null;
        }

        int[][] directions;

        if (blackSide) {
            if (player == BLACK) {
                directions = new int[][] { {+1, -1}, {+1, +1} };     
            } else { // BLACK_KING
                directions = new int[][] { {+1, -1}, {+1, +1}, {-1, -1}, {-1, +1} };
            }

            for (int i = 0; i < directions.length; i++) {
                int directionR = directions[i][0];
                int directionC = directions[i][1];

                int normalJumpRow  = row + directionR;
                int normalJumpCol  = col + directionC;
                int jumpRow = row + 2 * directionR;
                int jumpCol = col + 2 * directionC;

                if (normalJumpRow < 0 || normalJumpRow >= 8 || normalJumpCol < 0 || normalJumpCol >= 8) {
                    continue;
                }
                if (jumpRow < 0 || jumpRow >= 8 || jumpCol < 0 || jumpCol >= 8) {
                    continue;
                }

                int normalJumpPiece = board[normalJumpRow][normalJumpCol];
                int JumpToPiece = board[jumpRow][jumpCol];

                // Must capture RED or RED_KING and land on EMPTY
                if ((normalJumpPiece == RED || normalJumpPiece == RED_KING) && JumpToPiece == EMPTY) {
                    CheckersMove firstMove = new CheckersMove(row, col, jumpRow, jumpCol);
                    StartingMoves.add(firstMove);
                }
            }

        } else if (redSide) {
 
            if (player == RED) {
            	//these are the possible directions red player can go
                directions = new int[][] { {-1, -1}, {-1, +1} };      
            } else { //these are the possible directions red king can go
                directions = new int[][] { {-1, -1}, {-1, +1}, {+1, -1}, {+1, +1} };
            }

            for (int i = 0; i < directions.length; i++) {
                int directionsR = directions[i][0];
                int directionsC = directions[i][1];

                int normalJumpRow  = row + directionsR;
                int normalJumpCol  = col + directionsC;
                //we want to try and see if the indeces past the enemy are empty
                int jumpRow = row + 2 * directionsR;
                int jumpCol = col + 2 * directionsC;

                // Bounds check
                if (normalJumpRow < 0 || normalJumpRow >= 8 || normalJumpCol < 0 || normalJumpCol >= 8) {
                    continue;
                }
                if (jumpRow < 0 || jumpRow >= 8 || jumpCol < 0 || jumpCol >= 8) {
                    continue;
                }

                int normalJumpPiece = board[normalJumpRow][normalJumpCol];
                int jumpPiece = board[jumpRow][jumpCol];

                if ((normalJumpPiece == BLACK || normalJumpPiece == BLACK_KING) &&  jumpPiece == EMPTY) {
                    CheckersMove firstMove = new CheckersMove(row, col, jumpRow, jumpCol);
                    StartingMoves.add(firstMove);
                }
            }
        }

        if (StartingMoves.isEmpty()) {
            return null;
        }
        return StartingMoves;
    }
    
    
    //Checks to see if the row and column were already added to jumps
    boolean Visited(CheckersMove move, int r, int c) {
        for (int i = 0; i < move.rows.size(); i++) {
            if (move.rows.get(i) == r && move.cols.get(i) == c) {
                return true;
            }
        }
        return false;
    }

}
 


