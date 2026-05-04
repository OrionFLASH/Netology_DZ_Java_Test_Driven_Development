package ru.netology.phonebook;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NavigableSet;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Набор unit-тестов для проверки поведения PhoneBook.
 */
class PhoneBookTest {
    private PhoneBook phoneBook;

    @BeforeEach
    void setUp() {
        phoneBook = new PhoneBook();
    }

    @Test
    void shouldAddContactAndReturnCurrentCount() {
        final int contactsAfterFirstAdd = phoneBook.add("Анна", "+79000000001");
        final int contactsAfterSecondAdd = phoneBook.add("Борис", "+79000000002");

        assertEquals(1, contactsAfterFirstAdd);
        assertEquals(2, contactsAfterSecondAdd);
    }

    @Test
    void shouldNotIncreaseCountWhenNameAlreadyExists() {
        phoneBook.add("Анна", "+79000000001");
        final int contactsAfterDuplicateAdd = phoneBook.add("Анна", "+79000009999");

        assertEquals(1, contactsAfterDuplicateAdd);
        assertEquals("+79000000001", phoneBook.findByName("Анна"));
    }

    @Test
    void shouldFindNameByNumber() {
        phoneBook.add("Анна", "+79000000001");

        final String contactName = phoneBook.findByNumber("+79000000001");

        assertEquals("Анна", contactName);
    }

    @Test
    void shouldReturnNullWhenNumberNotFound() {
        final String contactName = phoneBook.findByNumber("+79009999999");

        assertNull(contactName);
    }

    @Test
    void shouldFindNumberByName() {
        phoneBook.add("Анна", "+79000000001");

        final String contactNumber = phoneBook.findByName("Анна");

        assertEquals("+79000000001", contactNumber);
    }

    @Test
    void shouldReturnNullWhenNameNotFound() {
        final String contactNumber = phoneBook.findByName("Неизвестный");

        assertNull(contactNumber);
    }

    @Test
    void shouldPrintAllNamesInAlphabeticalOrder() {
        phoneBook.add("Сергей", "+79000000003");
        phoneBook.add("Анна", "+79000000001");
        phoneBook.add("Борис", "+79000000002");

        final NavigableSet<String> expectedNames = new TreeSet<>();
        expectedNames.add("Анна");
        expectedNames.add("Борис");
        expectedNames.add("Сергей");

        assertEquals(expectedNames, phoneBook.printAllNames());
    }
}
