package ru.netology.phonebook;

import java.util.HashMap;
import java.util.Map;
import java.util.NavigableSet;
import java.util.TreeSet;

/**
 * Телефонная книга для хранения контактов и быстрого поиска
 * как по имени, так и по номеру телефона.
 */
public class PhoneBook {
    private final Map<String, String> nameToNumber = new HashMap<>();
    private final Map<String, String> numberToName = new HashMap<>();
    private final NavigableSet<String> sortedNames = new TreeSet<>();

    /**
     * Добавляет новый контакт в телефонную книгу.
     * По условию задачи имя контакта уникально.
     *
     * @param name имя контакта
     * @param number номер телефона
     * @return общее количество контактов после добавления
     */
    public int add(final String name, final String number) {
        if (nameToNumber.containsKey(name)) {
            return nameToNumber.size();
        }

        nameToNumber.put(name, number);
        numberToName.put(number, name);
        sortedNames.add(name);
        return nameToNumber.size();
    }

    /**
     * Находит имя контакта по номеру без полного перебора.
     *
     * @param number номер телефона
     * @return имя контакта или {@code null}, если контакт не найден
     */
    public String findByNumber(final String number) {
        return numberToName.get(number);
    }

    /**
     * Находит номер контакта по имени без полного перебора.
     *
     * @param name имя контакта
     * @return номер телефона или {@code null}, если контакт не найден
     */
    public String findByName(final String name) {
        return nameToNumber.get(name);
    }

    /**
     * Возвращает все имена в алфавитном порядке.
     * Сортировка достигается за счет структуры данных TreeSet.
     *
     * @return отсортированный набор имен
     */
    public NavigableSet<String> printAllNames() {
        return new TreeSet<>(sortedNames);
    }
}
