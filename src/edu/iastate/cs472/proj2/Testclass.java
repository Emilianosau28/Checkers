package edu.iastate.cs472.proj2;

public class Testclass {

	public static void main(String[] args) {
		//Starting board configuration StartingBoard = new CheckersData();
		//System.out.println(StartingBoard.toString());
		//CheckersMove[] Legals = StartingBoard.getLegalMoves(3);
		//System.out.println(Legals);
		//System.out.println(StartingBoard.CheckEmpty2sides(1, 1, 1));
		
		int[][] TestBoardOne = {{3,0,3,0,3,0,3,0},
							{0,0,0,3,0,3,0,3},
							{3,0,3,0,0,0,3,0},
							{0,3,0,0,0,3,0,0},
							{0,0,0,0,1,0,1,0},
							{0,1,0,1,0,1,0,0},
							{1,0,1,0,0,0,1,0},
							{0,1,0,1,0,1,0,1}};
		
		//Test for board #1 
//		CheckersData TestCheckerBoard = new CheckersData(TestBoardOne);
//		System.out.println(TestCheckerBoard.toString());
		
		
		int[][] TestBoardTwo = {
			    {0,3,0,3,0,0,0,0},
			    {3,0,3,0,3,0,3,0},
			    {0,0,0,3,0,3,0,3},
			    {0,1,0,0,0,0,0,0},
			    {0,0,0,0,3,0,0,0},
			    {1,0,1,0,1,0,1,0},
			    {0,1,0,1,0,1,0,1},
			    {1,0,0,0,1,0,1,0}
			};
		
		
		

//		CheckersData TestCheckerBoard = new CheckersData(TestBoardTwo);
//		System.out.println(TestCheckerBoard);
//		
//		CheckersMove[] Legals2 = TestCheckerBoard.getLegalMoves(1);
//		System.out.println(Legals2.length);
		
		
		int[][] TestBoardThree = {
			    {0,0,0,0,0,0,0,0},  // row 0
			    {0,0,0,0,0,0,0,0},  // row 1
			    {0,0,0,0,0,1,0,0},  // row 2: black at (2,3)
			    {0,4,0,0,4,0,0,0},  // row 3: landing square (3,2) is empty
			    {1,0,0,0,0,0,2,0},  // row 4: black at (4,1)
			    {0,0,0,0,0,0,0,3},  // row 5: red at (5,0)
			    {0,0,0,3,0,0,0,0},  // row 6
			    {0,0,1,0,0,0,0,0}   // row 7
			};
		
		CheckersData TestCheckerBoard = new CheckersData(TestBoardThree);
		System.out.println(TestCheckerBoard);
		
		CheckersMove[] Legals3 = TestCheckerBoard.getLegalMoves(2);
		//CheckersMove[] JumpLegals3 = TestCheckerBoard.getLegalJumpsFrom(4,5,0);
		System.out.println(Legals3.length);
		
		//System.out.println(JumpLegals3);
		TestCheckerBoard.makeMove(4, 0, 2, 2);
		
		System.out.println(TestCheckerBoard.toString());
		

		
		
	}
}
