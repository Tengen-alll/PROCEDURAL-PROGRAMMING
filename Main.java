
public static void main(String[] args) {
    test lab = new test();
    Scanner input = new Scanner(System.in);

    System.out.println("=== ПРОЦЕДУРНОЕ ПРОГРАММИРОВАНИЕ ===");

    while (true) {
        System.out.println("\nВыберите метод для демонстрации:");
        System.out.println("1 - Задание 1: Методы");
        System.out.println("2 - Задание 2: Условия");
        System.out.println("3 - Задание 3: Циклы");
        System.out.println("4 - Задание 4: Массивы");
        System.out.println("0 - Выход");
        System.out.print("Ваш выбор: ");

        int choice = lab.getValidInt(input, 0, 4);

        if (choice == 0) {
            System.out.println("Выход из программы...");
            break;
        }

        switch (choice) {
            case 1:
                demoTask1(lab, input);
                break;
            case 2:
                demoTask2(lab, input);
                break;
            case 3:
                demoTask3(lab, input);
                break;
            case 4:
                demoTask4(lab, input);
                break;
        }
    }

    input.close();
}

// ========== МЕТОДЫ ДЕМОНСТРАЦИИ С ПРОВЕРКАМИ ==========

private static void demoTask1(test lab, Scanner input) {
    while (true) {
        System.out.println("\n=== ЗАДАНИЕ 1: МЕТОДЫ ===");
        System.out.println("Выберите конкретное задание:");
        System.out.println("1 - Сумма знаков");
        System.out.println("2 - Есть ли позитив");
        System.out.println("3 - Большая буква");
        System.out.println("4 - Делитель");
        System.out.println("5 - Многократный вызов");
        System.out.println("0 - Назад в главное меню");
        System.out.print("Ваш выбор: ");

        int subChoice = lab.getValidInt(input, 0, 5);

        if (subChoice == 0) break;

        switch (subChoice) {
            case 1:
                System.out.print("Введите число: ");
                int num1 = lab.getValidInt(input);
                System.out.println("Сумма последних знаков числа равна: " + lab.sumLastNums(num1));
                break;
            case 2:
                System.out.print("Введите число: ");
                int num2 = lab.getValidInt(input);
                System.out.println("Ответ:" + lab.isPositive(num2));
                break;
            case 3:
                char ch = lab.getValidChar(input, "Введите символ: ");
                System.out.println("Ответ:" + lab.isUpperCase(ch));
                break;
            case 4:
                System.out.print("Введите первое число: ");
                int a = lab.getValidInt(input);
                System.out.print("Введите второе число: ");
                int b = lab.getValidInt(input);
                System.out.println("Ответ: " + lab.isDivisor(a, b));
                break;
            case 5:
                System.out.print("Введите первое число: ");
                int result = lab.getValidInt(input) % 10; // начинаем с последней цифры первого числа
                System.out.print("Введите второе число: ");
                result = lab.lastNumSum(result, lab.getValidInt(input));
                System.out.print("Введите третье число: ");
                result = lab.lastNumSum(result, lab.getValidInt(input));
                System.out.print("Введите четвертое число: ");
                result = lab.lastNumSum(result, lab.getValidInt(input));
                System.out.print("Введите пятое число: ");
                result = lab.lastNumSum(result, lab.getValidInt(input));
                System.out.println("Итоговый результат: " + result);
                break;
            default:
                System.out.println("Неверный выбор!");
        }
    }
}

private static void demoTask2(test lab, Scanner input) {
    while (true) {
        System.out.println("\n=== ЗАДАНИЕ 2: УСЛОВИЯ ===");
        System.out.println("Выберите конкретное задание:");
        System.out.println("1 - Безопасное деление");
        System.out.println("2 - Строка сравнения");
        System.out.println("3 - Тройная сумма");
        System.out.println("4 - Возраст");
        System.out.println("5 - Вывод дней недели");
        System.out.println("0 - Назад в главное меню");
        System.out.print("Ваш выбор: ");

        int subChoice = lab.getValidInt(input, 0, 5);

        if (subChoice == 0) break;

        switch (subChoice) {
            case 1:
                System.out.print("Введите делимое: ");
                int x = lab.getValidInt(input);
                System.out.print("Введите делитель: ");
                int y = lab.getValidInt(input);
                System.out.println("Ответ: " + lab.safeDiv(x, y));
                break;
            case 2:
                System.out.print("Введите первое число: ");
                int num1 = lab.getValidInt(input);
                System.out.print("Введите второе число: ");
                int num2 = lab.getValidInt(input);
                System.out.println("Ответ: " + lab.makeDecision(num1, num2));
                break;
            case 3:
                System.out.print("Введите первое число: ");
                int a = lab.getValidInt(input);
                System.out.print("Введите второе число: ");
                int b = lab.getValidInt(input);
                System.out.print("Введите третье число: ");
                int c = lab.getValidInt(input);
                System.out.println("Ответ: " + lab.sum3(a, b, c));
                break;
            case 4:
                int age = lab.getNonNegativeInt(input, "Введите возраст(≥0): ");
                System.out.println("Ответ: " + lab.age(age));
                break;
            case 5:
                System.out.print("Введите день недели: ");
                input.nextLine();
                String day = input.nextLine();
                if (day.trim().isEmpty()) {
                    System.out.println("Ошибка: введена пустая строка!");
                } else {
                    System.out.println("Выбран день:\"" + day + "\"");
                    lab.printDays(day);
                }
                break;
            default:
                System.out.println("Неверный выбор!");
        }
    }
}

private static void demoTask3(test lab, Scanner input) {
    while (true) {
        System.out.println("\n=== ЗАДАНИЕ 3: ЦИКЛЫ ===");
        System.out.println("Выберите конкретное задание:");
        System.out.println("1 - Числа наоборот");
        System.out.println("2 - Степень числа");
        System.out.println("3 - Одинаковость");
        System.out.println("4 - Левый треугольник");
        System.out.println("5 - Угадайка");
        System.out.println("0 - Назад в главное меню");
        System.out.print("Ваш выбор: ");

        int subChoice = lab.getValidInt(input, 0, 5);

        if (subChoice == 0) break;

        switch (subChoice) {
            case 1:
                System.out.print("Введите число(>=0): ");
                int num1 = lab.getNonNegativeInt(input,  "");
                System.out.println("Ответ: " + lab.reverseListNums(num1));
                break;
            case 2:
                System.out.print("Введите основание: ");
                int base = lab.getValidInt(input);
                int exponent = lab.getNonNegativeInt(input, "Введите степень (≥0): ");
                System.out.println("Ответ: " + lab.pow(base, exponent));
                break;
            case 3:
                System.out.print("Введите число: ");
                int num2 = lab.getValidInt(input);
                System.out.println("Ответ: " + lab.equalNum(num2));
                break;
            case 4:
                int size = lab.getPositiveInt(input, "Введите размер для треугольника(>0): ");
                System.out.println("Ответ:");
                lab.leftTriangle(size);
                break;
            case 5:
                System.out.println("Запуск игры Угадайка:");
                lab.guessGame();
                break;
            default:
                System.out.println("Неверный выбор!");
        }
    }
}

private static void demoTask4(test lab, Scanner input) {
    // Создание массива для всех заданий
    int size = lab.getPositiveInt(input, "Введите размер массива (>0): ");
    int[] arr = new int[size];

    System.out.println("Введите элементы массива:");
    for (int i = 0; i < size; i++) {
        System.out.print("Элемент " + i + ": ");
        arr[i] = lab.getValidInt(input); // любые числа
    }

    while (true) {
        System.out.println("\n=== ЗАДАНИЕ 4: МАССИВЫ ===");
        System.out.println("Выберите конкретное задание:");
        System.out.println("1 - Поиск последнего значения");
        System.out.println("2 - Добавление в массив");
        System.out.println("3 - Реверс");
        System.out.println("4 - Объединение");
        System.out.println("5 - Удалить негатив");
        System.out.println("0 - Назад в главное меню");
        System.out.print("Ваш выбор: ");

        int subChoice = lab.getValidInt(input, 0, 5);

        if (subChoice == 0) break;

        switch (subChoice) {
            case 1:
                // findLast - поиск любого числа
                System.out.print("Введите число для поиска (findLast): ");
                int searchNum = lab.getValidInt(input);
                System.out.println("findLast(arr, " + searchNum + "): " + lab.findLast(arr, searchNum));
                break;
            case 2:
                // add - добавление любого числа
                System.out.print("Введите число для добавления (add): ");
                int addNum = lab.getValidInt(input);
                int position = lab.getValidPosition(input, arr.length, "Введите позицию для добавления: ");
                int[] newArray = lab.add(arr, addNum, position);
                System.out.print("Новый массив: ");
                for (int num : newArray) {
                    System.out.print(num + " ");
                }
                System.out.println();
                break;
            case 3:
                // reverse - реверс массива с любыми числами
                int[] arrCopy = arr.clone();
                lab.reverse(arrCopy);
                System.out.print("Реверс массива: ");
                for (int num : arrCopy) {
                    System.out.print(num + " ");
                }
                System.out.println();
                break;
            case 4:
                // concat - объединение массивов с любыми числами
                int size2 = lab.getNonNegativeInt(input, "Введите размер второго массива (≥0): ");
                int[] arr2 = new int[size2];
                System.out.println("Введите элементы второго массива:");
                for (int i = 0; i < size2; i++) {
                    System.out.print("Элемент " + i + ": ");
                    arr2[i] = lab.getValidInt(input);
                }
                int[] concatArray = lab.concat(arr, arr2);
                System.out.print("Объединенный массив: ");
                for (int num : concatArray) {
                    System.out.print(num + " ");
                }
                System.out.println();
                break;
            case 5:
                // deleteNegative - работа с отрицательными числами
                int[] positiveArray = lab.deleteNegative(arr);
                System.out.print("Массив без отрицательных: ");
                for (int num : positiveArray) {
                    System.out.print(num + " ");
                }
                System.out.println();
                break;
            default:
                System.out.println("Неверный выбор!");
        }
    }
}