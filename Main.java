package Main;

import Books.Book;
import java.io.*;
import java.util.*;

public class Main {
    private static final String FILE_NAME = "books_db.txt";
    private static final Scanner skaner = new Scanner(System.in);

    public static void main(String[] args) {
        // Завантажуємо книги з файлу
        List<Book> knigi = new ArrayList<>();
        try {
            knigi = loadBooksFromFile(FILE_NAME);
            System.out.println("База даних успішно завантажена. Знайдено " + knigi.size() + " записів.");
        } catch (IOException e) {
            System.err.println("Помилка при завантаженні файлу бази даних: " + e.getMessage());
            // Продовжуємо з порожнім списком
        }

        while (true) {
            int vybir = -1;

            // вибір меню з перевіркою
            while (true) {
                System.out.println("\nОберіть дію:");
                System.out.println("1 - Список книг заданого автора");
                System.out.println("2 - Список книг заданого видавництва");
                System.out.println("3 - Список книг, що випущені після заданого року");
                System.out.println("4 - Додати нову книгу");
                System.out.println("5 - Видалити книгу за ID");
                System.out.println("6 - Показати всі книги");
                System.out.print("Ваш вибір: ");

                try {
                    vybir = skaner.nextInt();
                    skaner.nextLine(); // очистка буфера
                    if (vybir >= 1 && vybir <= 6) {
                        break; // правильний вибір
                    } else {
                        System.out.println("Неправильний ввід. Введіть число від 1 до 6.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Неправильний ввід. Потрібно ввести число.");
                    skaner.nextLine(); // очистка некоректного вводу
                }
            }

            switch (vybir) {
                case 1:
                    System.out.print("Введіть автора книги: ");
                    String avtor = skaner.nextLine().trim();
                    spysokKnigAvtor(knigi, avtor);
                    break;
                case 2:
                    System.out.print("Введіть назву видавництва: ");
                    String vydavnytstvo = skaner.nextLine().trim();
                    spysokKnigVydavnytstvo(knigi, vydavnytstvo);
                    break;
                case 3:
                    int rik = getIntInput("Введіть рік: ", "Рік повинен бути додатнім числом.", 1);
                    if (rik != -1) spysokKnigPisliaRoku(knigi, rik);
                    break;
                case 4:
                    addNewBook(knigi);
                    break;
                case 5:
                    int id = getIntInput("Введіть ID книги для видалення: ", "ID повинен бути додатнім числом.", 1);
                    if (id != -1) deleteBookById(knigi, id);
                    break;
                case 6:
                    showAllBooks(knigi);
                    break;
            }

            // запит на продовження
            String prodovzhyty;
            while (true) {
                System.out.print("\nБажаєте продовжити? (т/н): ");
                prodovzhyty = skaner.nextLine().trim();
                if (prodovzhyty.equalsIgnoreCase("т")) {
                    break; // продовжуємо цикл
                } else if (prodovzhyty.equalsIgnoreCase("н")) {
                    try {
                        saveBooksToFile(knigi, FILE_NAME);
                        System.out.println("Зміни збережено до файлу " + FILE_NAME);
                    } catch (IOException e) {
                        System.err.println("Помилка при збереженні даних у файл: " + e.getMessage());
                    }
                    System.out.println("Програму завершено.");
                    skaner.close();
                    return;
                } else {
                    System.out.println("Неправильний ввід. Введіть 'т' або 'н'.");
                }
            }
        }
    }

    // для коректного зчитування цілого числа
    private static int getIntInput(String prompt, String errorMsg, int minValue) {
        int value = -1;
        while (true) {
            System.out.print(prompt);
            try {
                value = skaner.nextInt();
                skaner.nextLine();
                if (value >= minValue) {
                    return value;
                } else {
                    System.out.println(errorMsg);
                }
            } catch (InputMismatchException e) {
                System.out.println("Неправильний ввід. Потрібно ввести число.");
                skaner.nextLine();
            }
        }
    }

    // для коректного зчитування дійсного числа
    private static double getDoubleInput(String prompt, String errorMsg, double minValue) {
        double value = -1;
        while (true) {
            System.out.print(prompt);
            try {
                value = skaner.nextDouble();
                skaner.nextLine();
                if (value >= minValue) {
                    return value;
                } else {
                    System.out.println(errorMsg);
                }
            } catch (InputMismatchException e) {
                System.out.println("Неправильний ввід. Потрібно ввести дійсне число.");
                skaner.nextLine();
            }
        }
    }


    // --- Функції роботи з файлом ---

    // Завантаження книг з текстового файлу
    public static List<Book> loadBooksFromFile(String fileName) throws IOException {
        List<Book> books = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Файл бази даних не знайдено. Буде створено новий файл після першого збереження.");
            return books;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                try {
                    String[] parts = line.split(";");
                    if (parts.length == 7) {
                        int id = Integer.parseInt(parts[0].trim());
                        String nazva = parts[1].trim();
                        String avtor = parts[2].trim();
                        String vydavnytstvo = parts[3].trim();
                        int rik = Integer.parseInt(parts[4].trim());
                        int storinky = Integer.parseInt(parts[5].trim());
                        double tsina = Double.parseDouble(parts[6].trim());
                        books.add(new Book(id, nazva, avtor, vydavnytstvo, rik, storinky, tsina));
                    }
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.err.println("Пропущено некоректний рядок у файлі: " + line);
                }
            }
        }
        return books;
    }

    // Збереження книг у текстовий файл
    public static void saveBooksToFile(List<Book> books, String fileName) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Book book : books) {
                bw.write(book.toFileString());
                bw.newLine();
            }
        }
    }

    // --- Функції CRUD ---

    // Додавання нової книги
    public static void addNewBook(List<Book> knigi) {
        int maxId = knigi.stream().mapToInt(Book::getId).max().orElse(0);
        int newId = maxId + 1;

        System.out.println("Створення нової книги (ID: " + newId + ")");
        System.out.print("Введіть назву: ");
        String nazva = skaner.nextLine().trim();
        System.out.print("Введіть автора: ");
        String avtor = skaner.nextLine().trim();
        System.out.print("Введіть видавництво: ");
        String vydavnytstvo = skaner.nextLine().trim();

        int rik = getIntInput("Введіть рік видання: ", "Рік повинен бути > 0.", 1);
        int storinky = getIntInput("Введіть кількість сторінок: ", "Сторінок повинно бути > 0.", 1);
        double tsina = getDoubleInput("Введіть ціну: ", "Ціна повинна бути > 0.", 0.01);

        if (rik != -1 && storinky != -1 && tsina != -1) {
            Book newBook = new Book(newId, nazva, avtor, vydavnytstvo, rik, storinky, tsina);
            knigi.add(newBook);
            System.out.println("Книгу успішно додано: " + newBook);
        } else {
            System.out.println("Додавання книги скасовано через некоректний ввід.");
        }
    }

    // Видалення книги за ID
    public static void deleteBookById(List<Book> knigi, int id) {
        boolean znaydeno = knigi.removeIf(book -> book.getId() == id);

        if (znaydeno) {
            System.out.println("Книгу з ID " + id + " успішно видалено.");
        } else {
            System.out.println("Книгу з ID " + id + " не знайдено.");
        }
    }

    // Показати всі книги
    public static void showAllBooks(List<Book> knigi) {
        if (knigi.isEmpty()) {
            System.out.println("База даних порожня.");
            return;
        }
        System.out.println("\n--- Усі книги в базі даних ---");
        for (Book book : knigi) {
            System.out.println(book);
        }
        System.out.println("-----------------------------");
    }

    // --- Функції пошуку (оновлено для List) ---

    // a) книги автора
    public static void spysokKnigAvtor(List<Book> knigi, String avtor) {
        boolean znaydeno = false;
        System.out.println("\n--- Книги автора: " + avtor + " ---");
        for (Book book : knigi) {
            if (book.getAvtor().equalsIgnoreCase(avtor)) {
                System.out.println(book);
                znaydeno = true;
            }
        }
        if (!znaydeno) System.out.println("Книг цього автора не знайдено.");
        System.out.println("----------------------------------------");
    }

    // b) книги видавництва
    public static void spysokKnigVydavnytstvo(List<Book> knigi, String vydavnytstvo) {
        boolean znaydeno = false;
        System.out.println("\n--- Книги видавництва: " + vydavnytstvo + " ---");
        for (Book book : knigi) {
            if (book.getVydavnytstvo().equalsIgnoreCase(vydavnytstvo)) {
                System.out.println(book);
                znaydeno = true;
            }
        }
        if (!znaydeno) System.out.println("Книг цього видавництва не знайдено.");
        System.out.println("-----------------------------------------------");
    }

    // c) книги після року
    public static void spysokKnigPisliaRoku(List<Book> knigi, int rik) {
        boolean znaydeno = false;
        System.out.println("\n--- Книги після " + rik + " року ---");
        for (Book book : knigi) {
            if (book.getRik() > rik) {
                System.out.println(book);
                znaydeno = true;
            }
        }
        if (!znaydeno) System.out.println("Книг після " + rik + " року не знайдено.");
        System.out.println("------------------------------------");
    }
}