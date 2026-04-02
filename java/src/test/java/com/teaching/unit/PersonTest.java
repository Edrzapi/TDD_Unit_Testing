// ============================================================
// PersonTest: JUnit 5 basics
// ============================================================
// Covers: @BeforeEach, assertNotNull, assertEquals, assertTrue
// Pattern: one test per behaviour, fresh instance per test
// ============================================================
package com.teaching.unit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.teaching.model.Person;

public class PersonTest {

    private Person person;

    @BeforeEach
    public void setup() {
        // fresh instance for every test
        person = null;
    }

    // ------------------------------------------------------------
    // Constructor tests
    // ------------------------------------------------------------

    @Test
    public void testDefaultConstructor() {
        person = new Person();

        assertNotNull(person);
        assertTrue(person instanceof Person);
    }

    @Test
    public void testParameterisedConstructor() {
        person = new Person("Bob", "Bobson", 23, "bob@example.co.uk");

        assertNotNull(person);
        assertTrue(person instanceof Person);
    }

    // ------------------------------------------------------------
    // Getter tests
    // ------------------------------------------------------------

    @Test
    public void testGetFirstName() {
        person = new Person("Bob", "Bobson", 23, "bob@example.co.uk");

        assertEquals("Bob", person.getFirstName());
    }

    @Test
    public void testGetLastName() {
        person = new Person("Bob", "Bobson", 23, "bob@example.co.uk");

        assertEquals("Bobson", person.getLastName());
    }

    @Test
    public void testGetAge() {
        person = new Person("Bob", "Bobson", 23, "bob@example.co.uk");

        assertEquals(23, person.getAge());
    }

    @Test
    public void testGetEmail() {
        person = new Person("Bob", "Bobson", 23, "bob@example.co.uk");

        assertEquals("bob@example.co.uk", person.getEmail());
    }

    // ------------------------------------------------------------
    // Setter tests
    // ------------------------------------------------------------

    @Test
    public void testSetFirstName() {
        person = new Person("Bob", "Bobson", 23, "bob@example.co.uk");
        person.setFirstName("Robert");

        assertEquals("Robert", person.getFirstName());
    }

    @Test
    public void testSetAge() {
        person = new Person("Bob", "Bobson", 23, "bob@example.co.uk");
        person.setAge(30);

        assertEquals(30, person.getAge());
    }

    // ------------------------------------------------------------
    // Business method tests
    // ------------------------------------------------------------

    @Test
    public void testGetFullName() {
        person = new Person("Bob", "Bobson", 23, "bob@example.co.uk");

        assertEquals("Bob Bobson", person.getFullName());
    }

    @Test
    public void testIsAdultTrue() {
        person = new Person("Bob", "Bobson", 23, "bob@example.co.uk");

        assertTrue(person.isAdult());
    }

    @Test
    public void testIsAdultFalse() {
        person = new Person("Charlie", "Young", 15, "charlie@example.co.uk");

        assertFalse(person.isAdult());
    }

    @Test
    public void testIsAdultBoundary() {
        person = new Person("Jane", "Doe", 18, "jane@example.co.uk");

        assertTrue(person.isAdult());
    }
}
