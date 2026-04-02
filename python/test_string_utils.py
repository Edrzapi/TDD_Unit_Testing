# ============================================================
# pytest: String Utility Tests
# ============================================================
# Demonstrates testing pure functions, edge cases, and
# parametrised inputs for string operations.
# ============================================================

import pytest


def reverse_string(s):
    return s[::-1]


def is_palindrome(s):
    cleaned = "".join(c.lower() for c in s if c.isalnum())
    return cleaned == cleaned[::-1]


def truncate(s, max_length, suffix="..."):
    if len(s) <= max_length:
        return s
    return s[:max_length - len(suffix)] + suffix


# ------------------------------------------------------------
# Tests
# ------------------------------------------------------------

class TestReverseString:
    def test_basic(self):
        assert reverse_string("hello") == "olleh"

    def test_empty(self):
        assert reverse_string("") == ""

    def test_single_char(self):
        assert reverse_string("a") == "a"

    def test_palindrome(self):
        assert reverse_string("racecar") == "racecar"


class TestIsPalindrome:
    @pytest.mark.parametrize("text", [
        "racecar",
        "A man a plan a canal Panama",
        "Was it a car or a cat I saw",
        "Madam, in Eden, I'm Adam",
    ])
    def test_palindromes(self, text):
        assert is_palindrome(text) is True

    @pytest.mark.parametrize("text", [
        "hello",
        "python",
        "not a palindrome",
    ])
    def test_non_palindromes(self, text):
        assert is_palindrome(text) is False


class TestTruncate:
    def test_short_string_unchanged(self):
        assert truncate("hi", 10) == "hi"

    def test_exact_length_unchanged(self):
        assert truncate("hello", 5) == "hello"

    def test_truncated_with_suffix(self):
        assert truncate("hello world", 8) == "hello..."

    def test_custom_suffix(self):
        assert truncate("hello world", 9, suffix="~") == "hello wo~"
