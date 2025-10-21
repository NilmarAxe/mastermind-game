# MASTERMIND: DECEPTION EDITION

A strategic code-breaking game where you face off against AI opponents that can deceive you.

## PROJECT STRUCTURE

```
mastermind-game/
├── src/
│   ├── main/
│   │   └── Main.java                          # Entry point
│   ├── model/
│   │   ├── Code.java                          # Code representation & comparison
│   │   ├── Feedback.java                      # Match feedback logic
│   │   ├── GameState.java                     # Game state management
│   │   └── Difficulty.java                    # Difficulty levels enum
│   ├── ai/
│   │   ├── AIStrategy.java                    # Strategy interface
│   │   ├── HonestStrategy.java                # Truthful AI
│   │   ├── DeceptiveStrategy.java             # Random deception AI
│   │   └── AdaptiveDeceptiveStrategy.java     # Smart deception AI
│   ├── game/
│   │   ├── GameController.java                # Main game loop controller
│   │   └── PerformanceAnalyzer.java           # Post-game analysis
│   ├── persistence/
│   │   ├── GameRecord.java                    # Individual game record
│   │   └── StatisticsManager.java             # Stats persistence & display
│   ├── ui/
│   │   └── ConsoleUI.java                     # User interface
│   └── test/
│       ├── CodeTest.java                      # Code logic tests
│       ├── FeedbackTest.java                  # Feedback logic tests
│       ├── AIStrategyTest.java                # AI behavior tests
│       └── TestRunner.java                    # Test suite runner
├── mastermind_stats.csv                       # Generated statistics file
```

## COMPILATION & EXECUTION

### Method 1: Manual Compilation (All Platforms)

```bash
# Compile all source files
javac -d bin src/**/*.java

# Run the game
java -cp bin main.Main

# Run tests
java -ea -cp bin test.TestRunner
```

### Method 2: Single Command Compilation

```bash
# Windows
javac -d bin src/main/*.java src/model/*.java src/ai/*.java src/game/*.java src/persistence/*.java src/ui/*.java src/test/*.java && java -cp bin main.Main

# Linux/Mac
javac -d bin src/**/*.java && java -cp bin main.Main
```

### Method 3: Using a Build Script

Create `build.sh` (Linux/Mac):
```bash
#!/bin/bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
java -cp bin main.Main
```

Create `build.bat` (Windows):
```batch
@echo off
if not exist bin mkdir bin
dir /s /B src\*.java > sources.txt
javac -d bin @sources.txt
java -cp bin main.Main
del sources.txt
```

Make executable and run:
```bash
chmod +x build.sh
./build.sh
```

## GAME FEATURES

### Difficulty Levels
- **EASY**: 6-digit codes, 12 attempts, 4 colors
- **MEDIUM**: 4-digit codes, 10 attempts, 6 colors
- **HARD**: 4-digit codes, 8 attempts, 6 colors
- **EXPERT**: 5-digit codes, 7 attempts, 8 colors

### AI Strategies
1. **Honest**: Always provides accurate feedback
2. **Deceptive**: 25% chance to lie about feedback
3. **Adaptive Deceptive**: Increases deception when player shows improvement

### Scoring System
- Base score: 1000 points
- Penalty: -50 points per attempt
- Time penalty: -2 points per second
- Difficulty bonus: +100 to +500 points based on level

## GAMEPLAY

1. Select difficulty level (Easy/Medium/Hard/Expert)
2. Choose AI strategy (Honest/Deceptive/Adaptive)
3. Make guesses by entering digit sequences
4. Analyze feedback:
   - **Exact matches**: Right color in right position
   - **Partial matches**: Right color in wrong position
5. Crack the code within the attempt limit

## STATISTICS TRACKING

The game automatically saves:
- Win/loss record
- Attempts per game
- Scores achieved
- Performance by difficulty
- Performance vs each AI strategy
- Top 5 high scores

Statistics are stored in `mastermind_stats.csv` and displayed between games.

## WINNING STRATEGIES

### Against Honest AI
1. Use systematic elimination: test each position methodically
2. Track which colors exist and narrow down positions
3. Prioritize exact matches over partial matches
4. Build a mental constraint model

### Against Deceptive AI
1. Look for logical contradictions in feedback
2. Trust early feedback more than later feedback
3. Use redundant validation guesses
4. If feedback seems inconsistent, suspect deception
5. Track patterns: deceptive AI increases lies over time

### Advanced Tactics
- **Adaptive AI** increases deception when you improve consecutively
- Early guesses are more reliable
- If stuck, make a "diagnostic" guess to test specific hypotheses
- Against adaptive AI, vary your approach to avoid pattern detection

## TESTING

Run the comprehensive test suite:

```bash
# Enable assertions and run tests
java -ea -cp bin test.TestRunner
```

Tests cover:
- Code creation and comparison logic
- Feedback calculation accuracy
- Edge cases (duplicates, no matches, etc.)
- AI strategy behavior
- Deception rate verification

## PERFORMANCE ANALYSIS

After each game, receive detailed analysis:
- **Efficiency rating**: Based on attempts used
- **Progress pattern**: Systematic vs erratic
- **Time performance**: Speed of decision-making
- **Strategy impact**: How AI affected gameplay
- **Recommendations**: Tailored improvement tips

## TECHNICAL DETAILS

- **Language**: Java 8+
- **Architecture**: MVC pattern with strategy pattern for AI
- **No external dependencies**: Pure Java implementation
- **Persistence**: CSV-based statistics storage
- **Testing**: Custom assertion-based unit tests

## EXAMPLE SESSION

```
╔════════════════════════════════════════════╗
║     MASTERMIND: DECEPTION EDITION         ║
╚════════════════════════════════════════════╝

SELECT DIFFICULTY:
1. EASY   - More attempts, simpler codes
2. MEDIUM - Balanced challenge
3. HARD   - Fewer attempts, strategic thinking required
4. EXPERT - Maximum colors and minimum attempts

Your choice (1-4): 2

→ Difficulty: MEDIUM
  Code length: 4
  Colors available: 6
  Max attempts: 10
  Score multiplier: x2

SELECT AI STRATEGY:
1. Honest - Always tells the truth
2. Deceptive - Occasionally lies to mislead you
3. Adaptive Deceptive - Increases deception when you're doing well

Your choice (1-3): 3

→ Strategy selected: Adaptive Deceptive
  Analyzes player progress and increases deception when detecting improvement patterns

COLOR REFERENCE:
  0 = Red
  1 = Blue
  2 = Green
  3 = Yellow
  4 = Orange
  5 = Purple

─────────────────────────────────────────
ATTEMPT 1 of 10
─────────────────────────────────────────
Enter your guess (4 digits, 0-5): 0123

Your guess: [0 1 2 3]
Feedback: [Exact: 1, Partial: 2]

[Game continues...]
```

## ARCHITECTURE HIGHLIGHTS

### Separation of Concerns
- **Model**: Pure game logic, no UI dependencies
- **AI**: Pluggable strategy pattern for different behaviors
- **Controller**: Orchestrates game flow
- **UI**: Isolated console interaction
- **Persistence**: Independent statistics management

### Design Patterns Used
- **Strategy Pattern**: AI strategies are interchangeable
- **MVC Pattern**: Clear separation of concerns
- **Immutability**: Core data structures are immutable
- **Dependency Injection**: Components receive dependencies

### Code Quality
- Comprehensive input validation
- Null safety checks
- Immutable collections returned from getters
- Clear exception messages
- Consistent naming conventions

## EXTENSIBILITY

Easy to extend:
- Add new AI strategies: Implement `AIStrategy` interface
- Add new difficulties: Extend `Difficulty` enum
- Change UI: Implement alternative UI classes
- Add multiplayer: Extend `GameController`
- Network play: Add network layer around `GameState`

## TROUBLESHOOTING

**Issue**: "Cannot find symbol" errors
**Solution**: Ensure all files are in correct package directories

**Issue**: Statistics not saving
**Solution**: Check write permissions in current directory

**Issue**: Tests failing
**Solution**: Run with `-ea` flag to enable assertions

**Issue**: OutOfMemoryError
**Solution**: Increase heap size: `java -Xmx512m -cp bin main.Main`

## LICENSE

Educational project - free to use and modify.
