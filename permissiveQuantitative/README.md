# Permissive Quantitative Energy Games Solver

A Java-based solver for energy games, parity games, and mean-payoff co-Büchi games with support for both standard and permissive strategies.

## Overview

This tool implements algorithms for solving quantitative games on graphs, including:
- **Energy Games**: Games with energy constraints where players must maintain non-negative energy levels
- **Parity Games**: Games with parity objectives
- **Mean-Payoff Co-Büchi Games**: Games combining mean-payoff and co-Büchi objectives

The solver supports both standard (memoryless) strategies and permissive strategies, allowing for more flexible solutions in game-theoretic scenarios.

## Features

- Standard energy solver based on Algorithm 4.2 from "Games on Graphs" by Fijalkow et al.
- Permissive energy solver for computing flexible winning strategies
- Incremental solving for games with changing objectives
- Robustness checking to analyze strategy resilience
- ANTLR-based parser for game specifications (.epg format)
- Support for multi-dimensional energy games
- JNI integration with C++ for performance-critical operations

## Requirements

- Java 17 or higher
- Gradle 8.8 or higher
- C++ compiler (for JNI components, optional)

## Building the Project

### Using Gradle Wrapper

```bash
# Build the project
./gradlew build

# Run tests
./gradlew test

# Create a fat JAR with all dependencies
./gradlew shadowJar
```

The compiled JAR will be located at:
- Standard build: `build/libs/permissiveQuantitative.jar`
- Fat JAR: `build/libs/permissiveQuantitative-all.jar`

## Usage

### Basic Usage

```bash
java -jar build/libs/permissiveQuantitative-all.jar --input <file-location> [options]
```

### Command-Line Options

| Option | Description | Default |
|--------|-------------|---------|
| `--game <type>` | Game type: `energy`, `parity`, or `mpCoBuechi` | `energy` |
| `--solver <type>` | Solver type (see below) | `standardSolver` |
| `--input <file>` | Input file location (.epg format) | *Required* |
| `--vertexLimit <n>` | Maximum vertices allowed | `500000` |
| `--weightLimit <n>` | Maximum weight/priority allowed | `100000` |
| `--robustness <criteria>` | Robustness termination criteria | `stopOnDeadend` |
| `--mode <mode> <params>` | Experiment mode | `incremental` |
| `--help` | Show help message | - |

### Solver Types

- **standardSolver**: Standard energy solver using memoryless strategies
- **permissiveSolver**: Permissive energy solver allowing multiple moves per state
- **assertCorrectness**: Verifies that standard and permissive solvers agree
- **checkRobustness**: Analyzes how many edges can be deleted before winning region changes
- **getReport**: Generates detailed solution report

### Robustness Criteria

- **stopOnDeadend**: Stops when any MIN player vertex becomes a deadend
- **allowDeadend**: Continues while no vertex loses due to new deadends
- **noDeadend**: Only deletes edges that don't create deadends

### Example Commands

Solve an energy game using standard solver:
```bash
java -jar build/libs/permissiveQuantitative-all.jar \
  --game energy \
  --solver standardSolver \
  --input examples/simpleEnergyGame.epg
```

Check robustness with permissive solver:
```bash
java -jar build/libs/permissiveQuantitative-all.jar \
  --game energy \
  --solver checkRobustness \
  --robustness stopOnDeadend \
  --input examples/energyGame.epg
```

Run incremental solving with 10 objectives:
```bash
java -jar build/libs/permissiveQuantitative-all.jar \
  --game mpCoBuechi \
  --mode incremental 10 \
  --input examples/synthcomp.epg
```

## Input File Format

The tool accepts `.epg` (Energy Parity Game) format files. The format is defined using ANTLR grammar in `src/main/antlr/EpgGrammar.g4`.

Example game files can be found in `src/test/resources/`.

## Project Structure

```
src/
├── main/
│   ├── antlr/          # ANTLR grammar definitions
│   ├── cpp/            # C++ JNI components for performance
│   ├── java/
│   │   └── com/
│   │       ├── energygamessolver/
│   │       │   ├── games/       # Game graph representations
│   │       │   ├── solvers/     # Solver implementations
│   │       │   ├── templates/   # Strategy templates
│   │       │   └── translator/  # Parser and translators
│   │       ├── parser/          # Generated parser code
│   │       └── utils/           # Utility classes
│   └── resources/
└── test/
    ├── java/           # JUnit tests
    └── resources/      # Test game files
```

## Dependencies

- **Guava**: Google core libraries
- **ANTLR 4**: Parser generator for game specification parsing
- **Lombok**: Boilerplate code reduction
- **JavaTuples**: Tuple data structures
- **JUnit Jupiter**: Testing framework

## Development

### Running Tests

```bash
./gradlew test

# View test reports
open build/reports/tests/test/index.html
```

### Code Style

- The project uses Lombok annotations to reduce boilerplate
- Follow Java naming conventions
- Add appropriate Javadoc for public APIs

## Algorithms

The solver implements various algorithms from game theory literature:

- **Standard Energy Solver**: Based on Algorithm 4.2 from "Games on Graphs" by Fijalkow et al.
- **Permissive Energy Solver**: Computes permissive strategies with activation energies
- **Mean-Payoff Co-Büchi Solver**: Combines mean-payoff and co-Büchi objectives

## Performance

For large graphs:
- Consider using `--vertexLimit` to prevent out-of-memory errors
- The C++ JNI components provide optimized performance for template finding
- Incremental solving can be more efficient for games with changing objectives

## Known Limitations

- Parity games are not fully supported yet
- Some features are experimental (marked with TODO in code)
- Large graphs (>500K vertices) may require significant memory

## Contributing

Contributions are welcome! Please ensure:
1. All tests pass (`./gradlew test`)
2. Code follows existing style conventions
3. New features include appropriate tests
4. Public APIs are documented

## License

[Add your license here]

## Authors

Created by ashwani

## References

- Fijalkow et al., "Games on Graphs"
- [Add other relevant academic references]

## Contact

[Add contact information or links to issues/discussions]
