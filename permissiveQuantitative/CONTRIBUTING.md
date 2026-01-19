# Contributing to Permissive Quantitative Energy Games Solver

Thank you for considering contributing to this project! This document provides guidelines for contributing.

## How to Contribute

### Reporting Bugs

If you find a bug, please create an issue with:
- A clear, descriptive title
- Steps to reproduce the bug
- Expected behavior vs actual behavior
- Your environment (OS, Java version, etc.)
- Sample input file if applicable

### Suggesting Enhancements

Enhancement suggestions are welcome! Please create an issue with:
- A clear description of the enhancement
- Use cases and motivation
- Possible implementation approach (optional)

### Pull Requests

1. **Fork the repository** and create your branch from `main`
2. **Write clear commit messages** describing what and why
3. **Add tests** for new functionality
4. **Ensure all tests pass**: `./gradlew test`
5. **Update documentation** if you change APIs or add features
6. **Follow the existing code style**

## Development Setup

### Prerequisites

- Java 17 or higher
- Gradle 8.8 or higher
- Git

### Setting Up Your Development Environment

```bash
# Clone your fork
git clone https://github.com/YOUR_USERNAME/permissiveQuantitative.git
cd permissiveQuantitative

# Build the project
./gradlew build

# Run tests
./gradlew test
```

## Code Style Guidelines

### Java Code

- **Naming**: Use camelCase for methods/variables, PascalCase for classes
- **Documentation**: Add Javadoc for all public classes and methods
- **Lombok**: Use Lombok annotations to reduce boilerplate (e.g., `@Getter`, `@Setter`)
- **Formatting**: Use 4 spaces for indentation, no tabs

Example:
```java
/**
 * Solves an energy game for the specified player.
 *
 * @param player The player to solve for (MIN or MAX)
 * @return The winning region for the specified player
 */
public HashSet<Integer> solveForPlayer(Player player) {
    // Implementation
}
```

### Testing

- Write unit tests for new functionality
- Place tests in `src/test/java` mirroring the main structure
- Use descriptive test method names: `testSolverWithDeadEnd()`
- Provide test resources in `src/test/resources/`

### Logging

- Use Java logging instead of `System.out.println` for production code
- Use appropriate log levels (FINE, INFO, WARNING, SEVERE)
- Console output is acceptable for the main CLI application

## Project Structure

```
src/main/java/com/energygamessolver/
├── games/          # Game graph data structures
├── solvers/        # Solver implementations
├── templates/      # Strategy template classes
├── translator/     # Parser and translation logic
└── PermissiveQuantitative.java  # Main entry point
```

## Adding New Features

### Adding a New Solver

1. Create a new class in `src/main/java/com/energygamessolver/solvers/`
2. Extend appropriate base class or interface
3. Add tests in `src/test/java/com/energygamessolver/solvers/`
4. Update `PermissiveQuantitative.java` to integrate your solver
5. Update README.md with usage documentation

### Adding New Game Types

1. Create game graph class in `src/main/java/com/energygamessolver/games/`
2. Add parser support in translator package if needed
3. Add test cases with sample game files
4. Document the file format

## Testing

### Running Tests

```bash
# Run all tests
./gradlew test

# Run tests for a specific class
./gradlew test --tests "StandardEnergySolverTest"

# View test report
open build/reports/tests/test/index.html
```

### Writing Tests

```java
@Test
void testEnergySolver() {
    EnergyGameGraph graph = createTestGraph();
    StandardEnergySolver solver = new StandardEnergySolver(graph);
    
    HashSet<Integer> winningRegion = solver.solveForPlayer(Player.MIN);
    
    assertTrue(winningRegion.contains(expectedVertex));
    assertEquals(expectedSize, winningRegion.size());
}
```

## Documentation

- **README.md**: Update if you add features or change usage
- **Javadoc**: Document all public APIs
- **Code comments**: Explain complex algorithms or non-obvious logic
- **Examples**: Add example input files for new features

## Performance Considerations

- Large graphs can consume significant memory
- Profile before optimizing
- Consider algorithmic improvements over micro-optimizations
- Test with graphs of varying sizes

## Git Commit Messages

Write clear commit messages:
```
Add permissive mean-payoff solver

- Implements algorithm from Paper X
- Adds tests for basic scenarios
- Updates documentation
```

Format:
- First line: Brief summary (50 chars or less)
- Blank line
- Detailed explanation if needed (wrap at 72 chars)

## Questions?

If you have questions:
- Check existing issues
- Create a new issue with the "question" label
- Reach out to maintainers

## Code of Conduct

- Be respectful and inclusive
- Focus on constructive feedback
- Help create a welcoming environment

## License

By contributing, you agree that your contributions will be licensed under the MIT License.

Thank you for contributing! 🎉
