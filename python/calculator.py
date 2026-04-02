# ============================================================
# Calculator: subject under test
# ============================================================

class Calculator:

    def add(self, a, b):
        return a + b

    def subtract(self, a, b):
        return a - b

    def multiply(self, a, b):
        return a * b

    def divide(self, a, b):
        if b == 0:
            raise ValueError("Cannot divide by zero")
        return a / b

    def factorial(self, n):
        if n < 0:
            raise ValueError("n must be >= 0")
        if n <= 1:
            return 1
        return n * self.factorial(n - 1)
