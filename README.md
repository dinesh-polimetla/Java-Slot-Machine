# Java Console Slot Machine 🎰

A simple, interactive command-line slot machine game built in Java. Test your luck, place your bets, and spin the emoji reels to win big!

## 🎮 Features
- **Interactive Gameplay:** Play directly from your terminal/console.
- **Emoji Reels:** Uses fun emojis (😒, 👍, 😊, 😎, 😍) as slot symbols.
- **Dynamic Betting:** Place custom bets based on your current balance.
- **Payout Multipliers:** Different payouts for "Jackpot" (3 matches) and "Partial" (2 consecutive matches) wins depending on the emoji.
- **Balance Tracking:** Keeps track of your total funds and calculates your net winnings/losses when you exit.

## 📜 Rules of the Game
1. You start with a default balance of **$100**.
2. A random sequence of 3 emojis will be selected per spin.
3. **Jackpot:** If your spin results in all 3 matching emojis, you win a massive multiplier!
4. **Partial Win:** If you get 2 *consecutive* emojis of the same type (e.g., `😊 | 😊 | 😎` or `👍 | 😍 | 😍`), you get a smaller multiplier based on the matched symbol.
    * *Note: Getting the 1st and 3rd emoji to match (e.g., `😎 | 😒 | 😎`) does not count as a win.*
5. The game continues until you choose to quit or run out of funds.

## 💰 Payout Structure

| Emoji | Partial Win (2 Consecutive) | Jackpot Win (3 Matching) |
| :---: | :---: | :---: |
|  😒   | 1x Bet | 3x Bet |
|  👍   | 2x Bet | 4x Bet |
|  😊   | 3x Bet | 5x Bet |
|  😎   | 4x Bet | 10x Bet |
|  😍   | 5x Bet | 20x Bet |

## 🛠️ Prerequisites
To run this game, you need to have Java installed on your machine.
* [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) 8 or higher.

## 🚀 How to Run

1. Clone this repository or download the `Main.java` file.
2. Open your terminal or command prompt and navigate to the directory where the file is saved.
3. Compile the Java file using the following command:
   ```bash
   javac Main.java
   

