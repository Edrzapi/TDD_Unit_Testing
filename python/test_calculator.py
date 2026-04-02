# ============================================================
# pytest: Calculator Tests
# ============================================================
# Run with: pytest python/ -v
#
# TDD cycle:
#   1. Write a failing test (Red)
#   2. Write the minimum code to pass (Green)
#   3. Refactor without changing behaviour (Refactor)
# ============================================================

import pytest
from calculator import Calculator


@pytest.fixture
def calc():
    """Fresh Calculator instance for each test."""
    return Calculator()


# ------------------------------------------------------------
# Happy path tests
# ------------------------------------------------------------

class TestAdd:
    def test_two_positives(self, calc):
        assert calc.add(2, 3) == 5

    def test_negative_numbers(self, calc):
        assert calc.add(-3, -7) == -10

    def test_zero(self, calc):
        assert calc.add(0, 0) == 0


class TestSubtract:
    def test_basic(self, calc):
        assert calc.subtract(10, 4) == 6

    def test_negative_result(self, calc):
        assert calc.subtract(3, 8) == -5


class TestMultiply:
    def test_basic(self, calc):
        assert calc.multiply(3, 4) == 12

    def test_by_zero(self, calc):
        assert calc.multiply(100, 0) == 0


class TestDivide:
    def test_exact(self, calc):
        assert calc.divide(10, 2) == 5.0

    def test_decimal_result(self, calc):
        assert calc.divide(7, 2) == 3.5

    def test_divide_by_zero_raises(self, calc):
        with pytest.raises(ValueError, match="Cannot divide by zero"):
            calc.divide(10, 0)


# ------------------------------------------------------------
# Parametrised tests: same logic, many inputs
# ------------------------------------------------------------

class TestFactorial:
    @pytest.mark.parametrize("n, expected", [
        (0, 1),
        (1, 1),
        (5, 120),
        (10, 3628800),
    ])
    def test_known_values(self, calc, n, expected):
        assert calc.factorial(n) == expected

    def test_negative_raises(self, calc):
        with pytest.raises(ValueError, match="n must be >= 0"):
            calc.factorial(-1)
