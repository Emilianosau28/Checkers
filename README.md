
# Checkers Game
This project implements a Checkers game engine in Java, including full board representation, legal move generation, jump logic, multi-jump sequences, king movement, and support for two different adversarial search algorithms (Alpha-Beta Search and Monte Carlo Tree Search). 
The program correctly follows standard American Checkers rules. The implementation includes detailed handling of captures, king promotions (when piece moves to the first row of the opposite side) , multi-step jumps using depth-first expansion.
This README provides notes about how to compile, run, and test the program.

#Running the program
Please run the Checkers.java class to open up the GUI and from there in the console it will prompt you to select how you would like the agent to play meaning what algorithm the agent you are playing against should play and from there you play. 

# Execution of Code
My code operates by utilizing the provided Checkers.java class. Upon starting a new game you can select 1,2, or 3 which will give you either a AlphaBeta, MonteCarlo, or random opponent. If AlphaBeta is selected then the alpha beta algorithm will be performed with a max depth of 3. This algorithm will then determine what is the optimal move 
based on the self-made heuristic based on the number of moves each player can make. If MonteCarlo is selected then a Monte Carlo algorithm is performed where the algorithm performs 200 steps of selection, expansion, simulation, and back-propagation, eventually arriving at the optimal move. It utilizes a UCB function for determining the best state
to explore. 




