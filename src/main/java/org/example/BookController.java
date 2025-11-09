package org.example;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class BookController {
    private List<Book> books;
    private final BookView view;
    private final Random random;
    private final FileManager fileManager;
    private final Scanner scanner;

    public BookController() {
        this.view = new BookView();
        this.books = new ArrayList<>();
        this.random = new Random();
        this.fileManager = new FileManager();
        this.scanner = new Scanner(System.in);
        initializeBooks();
    }

    private void initializeBooks() {
        List<Book> sourceBooks = Arrays.asList(
                new Book("Захар Беркут", "Іван Франко", "Навчальна книга", 1883, 304, 155.00),
                new Book("Лісова пісня", "Леся Українка", "Книголав", 1911, 224, 180.00),
                new Book("Тигролови", "Іван Багряний", "Фоліо", 1944, 384, 195.00),
                new Book("Земля", "Ольга Кобилянська", "А-ба-ба-га-ла-ма-га", 1902, 352, 175.50),
                new Book("Кайдашева сім'я", "Іван Нечуй-Левицький", "ВСЛ", 1878, 416, 160.00),
                new Book("Хіба ревуть воли, як ясла повні?", "Панас Мирний", "КМ-Букс", 1880, 520, 210.00),
                new Book("Місто", "Валер'ян Підмогильний", "Рідна мова", 1928, 360, 225.00),
                new Book("Intermezzo", "Михайло Коцюбинський", "Vivat", 1908, 180, 140.00),
                new Book("Фелікс Австрія", "Софія Андрухович", "Видавництво Старого Лева", 2014, 420, 250.00),
                new Book("Ворошиловград", "Сергій Жадан", "КСД", 2010, 312, 230.50),
                new Book("Солодка Даруся", "Марія Матіос", "Наш Формат", 2004, 288, 190.00),
                new Book("Меланхолійний вальс", "Ольга Кобилянська", "Фоліо", 1894, 200, 150.00),
                new Book("Польові дослідження українського сексу", "Оксана Забужко", "Книголав", 1996, 270, 260.00),
                new Book("Чорний ворон", "Василь Шкляр", "Навчальна книга", 2009, 480, 220.00),
                new Book("Доця", "Тамара Горіха Зерня", "Білка", 2019, 390, 245.00),
                new Book("1984", "Джордж Оруелл", "Видавництво Старого Лева", 1949, 328, 220.00),
                new Book("Граф Монте-Крісто", "Александр Дюма", "А-ба-ба-га-ла-ма-га", 1844, 816, 240.00),
                new Book("Вбити пересмішника", "Гарпер Лі", "КМ-Букс", 1960, 350, 185.00),
                new Book("Гоббіт, або Туди і Звідти", "Джон Р.Р. Толкін", "Астролябія", 1937, 368, 270.00),
                new Book("Процес", "Франц Кафка", "Видавництво Жупанського", 1925, 256, 165.00),
                new Book("Гордість і упередження", "Джейн Остін", "Рідна мова", 1813, 544, 185.00),
                new Book("Великі надії", "Чарльз Діккенс", "КСД", 1861, 560, 205.00),
                new Book("Прощавай, зброє!", "Ернест Гемінґвей", "КМ-Букс", 1929, 464, 190.00),
                new Book("Сто років самотності", "Габріель Гарсія Маркес", "Фоліо", 1967, 417, 265.00),
                new Book("Алхімік", "Пауло Коельо", "Навчальна книга", 1988, 208, 130.00),
                new Book("Маленький принц", "Антуан де Сент-Екзюпері", "Vivat", 1943, 96, 95.00),
                new Book("Мовчання ягнят", "Томас Харріс", "Vivat", 1988, 544, 210.00),
                new Book("Володар мух", "Вільям Ґолдінґ", "Рідна мова", 1954, 288, 170.00),
                new Book("Портрет Доріана Грея", "Оскар Вайльд", "Молодь", 1890, 320, 175.00),
                new Book("Коротка історія часу", "Стівен Гокінг", "Науковий світ", 1988, 256, 220.00),
                new Book("Космос", "Карл Саган", "Наш Формат", 1980, 512, 195.00),
                new Book("Небезпечні зв'язки", "П'єр Шодерло де Лакло", "Книголав", 1782, 576, 235.00),
                new Book("Лоліта", "Володимир Набоков", "Астролябія", 1955, 320, 245.00),
                new Book("Три товариші", "Еріх Марія Ремарк", "КСД", 1936, 496, 215.00),
                new Book("Світ Софії", "Юстейн Ґордер", "Видавництво Жупанського", 1991, 560, 280.00),
                new Book("Двадцять тисяч льє під водою", "Жуль Верн", "КМ-Букс", 1870, 580, 200.00),
                new Book("1984 (перевидання)", "Джордж Оруелл", "Видавництво Старого Лева", 2021, 330, 230.00),
                new Book("Хроніки Нарнії: Лев, чаклунка і шафа", "Клайв С. Льюїс", "А-ба-ба-га-ла-ма-га", 1950, 170, 160.00),
                new Book("451 градус за Фаренгейтом", "Рей Бредбері", "Фоліо", 1953, 220, 175.00),
                new Book("Дюна", "Френк Герберт", "КСД", 1965, 680, 320.00),
                new Book("Квіти для Елджернона", "Деніел Кіз", "Наш Формат", 1966, 350, 205.00),
                new Book("Гаррі Поттер і філософський камінь", "Джоан Роулінг", "А-ба-ба-га-ла-ма-га", 1997, 340, 290.00),
                new Book("Злочин і кара (нове видання)", "Федір Достоєвський", "Класика", 1866, 640, 200.00),
                new Book("Кобзар", "Тарас Шевченко", "Навчальна книга", 1840, 600, 180.00),
                new Book("Сага про Відьмака: Останнє бажання", "Анджей Сапковський", "КМ-Букс", 1993, 300, 215.00),
                new Book("Грона гніву", "Джон Стейнбек", "Vivat", 1939, 650, 255.00),
                new Book("Тричі мені являлася любов", "Василь Стус", "Рідна мова", 1970, 150, 120.00),
                new Book("Тіні забутих предків", "Михайло Коцюбинський", "Книголав", 1911, 140, 135.00),
                new Book("Автостопом по Галактиці", "Дуглас Адамс", "Видавництво Жупанського", 1979, 240, 190.00),
                new Book("Портрет Доріана Грея (подарункове)", "Оскар Вайльд", "Молодь", 2020, 320, 280.00)
        );

        int size = 10 + random.nextInt(11);
        Set<Integer> usedIndices = new HashSet<>();

        while (books.size() < size) {
            int idx = random.nextInt(sourceBooks.size());
            if (!usedIndices.contains(idx)) {
                books.add(sourceBooks.get(idx));
                usedIndices.add(idx);
            }
        }
    }

    // Головний метод запуску системи книг
    public void run() {
        boolean running = true;

        while (running) {
            view.displayMenu();
            System.out.print("Виберіть опцію: ");

            try {
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        System.out.print("Введіть автора: ");
                        String author = scanner.nextLine().trim();
                        findBooksByAuthor(author);
                        break;

                    case "2":
                        System.out.print("Введіть видавництво: ");
                        String publisher = scanner.nextLine().trim();
                        findBooksByPublisher(publisher);
                        break;

                    case "3":
                        System.out.print("Введіть рік (книги видані пізніше): ");
                        try {
                            int year = Integer.parseInt(scanner.nextLine().trim());
                            findBooksAfterYear(year);
                        } catch (NumberFormatException e) {
                            view.displayMessage("Неправильний формат року! Введіть число.");
                        }
                        break;

                    case "4":
                        sortByPublisher();
                        break;

                    case "5":
                        displayAllBooks();
                        break;

                    case "6":
                        System.out.print("Введіть шлях до файлу для збереження (наприклад, books.dat): ");
                        String savePath = scanner.nextLine().trim();
                        if (savePath.isEmpty()) {
                            savePath = "books.dat";
                        }
                        saveBooksToFile(savePath);
                        break;

                    case "7":
                        System.out.print("Введіть шлях до файлу для завантаження (наприклад, books.dat): ");
                        String loadPath = scanner.nextLine().trim();
                        if (loadPath.isEmpty()) {
                            loadPath = "books.dat";
                        }
                        loadBooksFromFile(loadPath);
                        break;

                    case "0":
                        view.displayMessage("Повернення до головного меню...");
                        running = false;
                        break;

                    default:
                        view.displayMessage("Неправильний вибір! Спробуйте ще раз.");
                }

            } catch (Exception e) {
                view.displayMessage("Помилка: " + e.getMessage());
            }
        }
    }

    private void displayAllBooks() {
        List<Book> sortedBooks = new ArrayList<>(books);
        view.displayBooks(sortedBooks, "ВСІ КНИГИ:");
    }

    private void findBooksByAuthor(String author) {
        if (books.isEmpty()) {
            view.displayMessage("Масив книг порожній!");
            return;
        }
        List<Book> result = books.stream()
                .filter(b -> b.author().equalsIgnoreCase(author))
                .collect(Collectors.toList());
        view.displayBooks(result, "Книги автора: " + author);
    }

    private void findBooksByPublisher(String publisher) {
        if (books.isEmpty()) {
            view.displayMessage("Масив книг порожній!");
            return;
        }
        List<Book> result = books.stream()
                .filter(b -> b.publisher().equalsIgnoreCase(publisher))
                .collect(Collectors.toList());
        view.displayBooks(result, "Книги видавництва: " + publisher);
    }

    private void findBooksAfterYear(int year) {
        if (books.isEmpty()) {
            view.displayMessage("Масив книг порожній!");
            return;
        }
        List<Book> result = books.stream()
                .filter(b -> b.year() > year)
                .collect(Collectors.toList());
        view.displayBooks(result, "Книги, видані пізніше за " + year + " рік:");
    }

    private void sortByPublisher() {
        if (books.isEmpty()) {
            view.displayMessage("Масив книг порожній!");
            return;
        }
        List<Book> sorted = new ArrayList<>(books);
        sorted.sort(Comparator.comparing(Book::publisher)
                .thenComparing(Book::title));
        view.displayBooks(sorted, "СОРТУВАННЯ ЗА ВИДАВНИЦТВАМИ:");
    }

    private void saveBooksToFile(String filePath) {
        try {
            fileManager.saveBooksToFile(books, filePath);
            view.displayMessage("Книги успішно збережені!");
        } catch (IOException e) {
            view.displayMessage("Помилка при збереженні: " + e.getMessage());
        }
    }

    private void loadBooksFromFile(String filePath) {
        try {
            books = fileManager.loadBooksFromFile(filePath);
            view.displayMessage("Книги успішно завантажені! Завантажено: " + books.size() + " книг(и)");
        } catch (IOException e) {
            view.displayMessage("Помилка при читанні файлу: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            view.displayMessage("Помилка: невідомий формат даних у файлі");
        }
    }
}