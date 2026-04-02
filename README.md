# TDD Examples

Unit testing patterns and test-driven development examples across Python, Java, and C#. Each language folder contains a subject under test and its corresponding test suite.

## Who Is This For?

- Developers learning TDD and unit testing
- Delegates on testing or SDET courses
- Anyone wanting to see the same testing patterns across multiple languages

## Getting Started

### Python (pytest)

```bash
cd python
pip install pytest
pytest -v
```

### Java (JUnit 5)

```bash
cd java
mvn test
```

### C# (NUnit)

```bash
cd csharp
dotnet test
```

## Repository Structure

```
python/
    calculator.py            # Subject under test
    test_calculator.py       # pytest: fixtures, parametrize, exceptions
    test_string_utils.py     # pytest: pure functions, edge cases
java/
    (JUnit 5 examples)
csharp/
    (NUnit examples)
```

## Topics Covered

- **TDD cycle:** Red, Green, Refactor
- **Test structure:** Arrange, Act, Assert
- **Fixtures:** shared setup, fresh instances per test
- **Parametrised tests:** same logic, many inputs
- **Exception testing:** verifying errors are raised correctly
- **Edge cases:** zero, null, empty, boundary values
- **Test naming:** descriptive names that explain the scenario

## Testing Frameworks

| Language | Framework | Runner |
|----------|-----------|--------|
| Python | pytest | `pytest -v` |
| Java | JUnit 5 | `mvn test` |
| C# | NUnit | `dotnet test` |
