Guess The Word (Java)   

A simple console-based Guess The Word game built in Java.   
The game randomly selects a word and the player must guess it one letter at a time within a limited number of tries.   
 
Features
Random word selection using Random
Hidden word display using '-' characters
Letter-by-letter guessing
Tracks remaining tries
Win condition when the full word is revealed
Game over when tries reach 0
Clean object-oriented structure (separate classes for game logic and word handling)

Technologies Used   
Java   
Eclipse IDE   
Scanner (user input)   
Arrays + loops   
OOP concepts (classes, methods, constructors)   

How To Run

Clone the repository:   
git clone https://github.com/sporeci2000/guess-the-word-java.git

Open the project in Eclipse:   
File → Open Projects from File System…   
Select the cloned folder   

Run the program:   
Open src/game/Application.java   
Right-click → Run As → Java Application   

How To Play   
The game will display the hidden word using dashes (-)   
Type one letter and press Enter   
If the letter is in the word, it will be revealed   
If the letter is not in the word, you lose a try   
You win when all letters are revealed   

Future Improvements   
Prevent repeated guesses from counting against the player   
Add full word guessing option   
Show the full secret word on Game Over   
Add difficulty levels (easy/medium/hard)   
