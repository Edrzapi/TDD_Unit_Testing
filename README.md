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

### Java (JUnit 5 + Mockito)

```bash
cd java
mvn test
```

Requires Java 17+ and Maven.

### C# (NUnit)

Planned for a future update.

## Repository Structure

```
python/
    calculator.py            # Subject under test
    test_calculator.py       # pytest: fixtures, parametrize, exceptions
    test_string_utils.py     # pytest: pure functions, edge cases
java/
    pom.xml                  # JUnit 5, Mockito, AssertJ
    src/main/java/com/teaching/
        model/
            Person.java      # Simple POJO for testing
            Customer.java    # POJO with ID for DAO testing
        service/
            CustomerService.java
        dao/
            CustomerDao.java # Interface for CRUD operations
    src/test/java/com/teaching/
        unit/
            PersonTest.java           # JUnit 5: @BeforeEach, assertions
            CustomerServiceTest.java  # Mockito: @Mock, @InjectMocks, verify
        parameterised/
            ParameterisedTest.java    # @ValueSource, @CsvSource, @EnumSource
csharp/
    README.md                # Placeholder (NUnit examples planned)
```

## Topics Covered

- **TDD cycle:** Red, Green, Refactor
- **Test structure:** Arrange, Act, Assert (or GIVEN, WHEN, THEN)
- **Fixtures:** shared setup, fresh instances per test
- **Mocking:** isolating dependencies with Mockito
- **Parametrised tests:** same logic, many inputs
- **Exception testing:** verifying errors are raised correctly
- **Edge cases:** zero, null, empty, boundary values
- **Test naming:** descriptive names that explain the scenario

## Testing Frameworks

| Language | Framework | Runner |
|----------|-----------|--------|
| Python | pytest | `pytest -v` |
| Java | JUnit 5 + Mockito | `mvn test` |
| C# | NUnit | `dotnet test` |
