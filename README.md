# 🎲 Guess the Number – A Java Console Game  

A simple and fun **console-based number guessing game** built in **Java**.  
The computer randomly generates a number between **0 and 100**, and the player’s task is to guess it correctly.  
With each attempt, the game provides hints until the right number is guessed!  

---

## 🚀 Features
- ✅ Random number generation using `java.util.Random`  
- ✅ Interactive user input with `java.util.Scanner`  
- ✅ Helpful hints: *Too high* / *Too low* / *Correct*  
- ✅ Score tracking across multiple rounds  
- ✅ Option to continue playing or exit anytime  

---

## 🖥️ How to Play
1. Run the program in your terminal.  
2. Enter a number between **0 and 100**.  
3. The game will tell you if your guess is too high, too low, or correct.  
4. Keep guessing until you win 🎉  
5. Decide whether to **play again** or **quit**.  

---

## 📝 Example Gameplay
```
Enter a number between 0 to 100: 45  
Guessed number is greater than the number computer guessed. Try again!  

Enter a number between 0 to 100: 20  
Guessed number is less than the number computer guessed.  

Enter a number between 0 to 100: 30  
Yay! You guessed correct.  

Your current score: 3  
Do you want to play again? (yes/no): yes  
```

---

## 📂 Project Structure
```
GuessTheNumber.java   # Main class with game logic
```

---

## 🛠️ Technologies Used
- **Java SE**  
- **Random class** for number generation  
- **Scanner class** for user input  

---

## 🎯 Learning Outcomes
This project demonstrates:  
- Loops (`while`, `if-else` conditions)  
- Encapsulation (game logic inside `Game` class)  
- Random number generation  
- User interaction via console input/output  

Perfect for beginners learning **Java basics**!  

---

## ▶️ How to Run
1. Clone this repository or copy the source code.  
2. Compile the program:  
   ```bash
   javac GuessTheNumber.java
   ```
3. Run the program:  
   ```bash
   java GuessTheNumber
   ```

---

## 🌟 Future Improvements
- Add a **Graphical User Interface (GUI)** using Swing or JavaFX.  
- Implement difficulty levels (Easy, Medium, Hard).  
- Add a leaderboard for high scores.  

---

## 🙌 Acknowledgments
Inspired by classic number guessing games to make learning Java more fun!  
