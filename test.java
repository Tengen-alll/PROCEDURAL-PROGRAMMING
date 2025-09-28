import java.util.Scanner;
import java.util.Random;

public class test {
    private static Scanner scanner = new Scanner(System.in);

    // ========== ЗАДАНИЕ 1: МЕТОДЫ ==========


    public int sumLastNums(int x) {
        int lastDigit = x % 10;
        int secondLastDigit = (x / 10) % 10;
        return lastDigit + secondLastDigit;
    }


    public boolean isPositive(int x) {
        return x > 0;
    }


    public boolean isUpperCase(char x) {
        return x >= 'A' && x <= 'Z';
    }


    public boolean isDivisor(int a, int b) {
        return (a != 0 && b % a == 0) || (b != 0 && a % b == 0);
    }


    public int lastNumSum(int a, int b) {
        return (Math.abs(a) % 10) + (Math.abs(b) % 10);
    }

    // ========== ЗАДАНИЕ 2: УСЛОВИЯ  ==========


    public double safeDiv(int x, int y) {
        if (y == 0) {
            return 0;
        }
        return (double) x / y;
    }


    public String makeDecision(int x, int y) {
        if (x < y) {
            return x + "<" + y;
        } else if (x > y) {
            return x + ">" + y;
        } else {
            return x + "==" + y;
        }
    }


    public boolean sum3(int x, int y, int z) {
        return x + y == z || x + z == y || y + z == x;
    }

    public String age(int x) {
        int lastDigit = x % 10;
        int lastTwoDigits = x % 100;

        if (lastDigit == 1 && lastTwoDigits != 11) {
            return x + " год";
        } else if ((lastDigit == 2 || lastDigit == 3 || lastDigit == 4) &&
                (lastTwoDigits < 12 || lastTwoDigits > 14)) {
            return x + " года";
        } else {
            return x + " лет";
        }
    }


    public void printDays(String x) {
        switch (x.toLowerCase()) {
            case "понедельник":
                System.out.println("понедельник");
            case "вторник":
                System.out.println("вторник");
            case "среда":
                System.out.println("среда");
            case "четверг":
                System.out.println("четверг");
            case "пятница":
                System.out.println("пятница");
            case "суббота":
                System.out.println("суббота");
            case "воскресенье":
                System.out.println("воскресенье");
                break;
            default:
                System.out.println("это не день недели");
        }
    }

    // ========== ЗАДАНИЕ 3: ЦИКЛЫ ==========


    public String reverseListNums(int x) {
        StringBuilder result = new StringBuilder();
        for (int i = x; i >= 0; i--) {
            result.append(i).append(" ");
        }
        return result.toString().trim();
    }


    public int pow(int x, int y) {
        int result = 1;
        for (int i = 0; i < y; i++) {
            result *= x;
        }
        return result;
    }


    public boolean equalNum(int x) {
        if (x == 0) return true;

        int lastDigit = x % 10;
        int temp = x;

        while (temp > 0) {
            if (temp % 10 != lastDigit) {
                return false;
            }
            temp /= 10;
        }
        return true;
    }


    public void leftTriangle(int x) {
        for (int i = 1; i <= x; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }


    public void guessGame() {
        Random random = new Random();
        int secretNumber = random.nextInt(10);
        int attempts = 0;
        int guess;

        do {
            System.out.print("Введите число от 0 до 9: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess == secretNumber) {
                System.out.println("Вы угадали!");
            } else {
                System.out.println("Вы не угадали, введите число от 0 до 9: ");
            }
        } while (guess != secretNumber);

        System.out.println("Вы отгадали число за " + attempts + " попытки");
    }

    // ========== ЗАДАНИЕ 4: МАССИВЫ  ==========


    public int findLast(int[] arr, int x) {
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == x) {
                return i;
            }
        }
        return -1;
    }


    public int[] add(int[] arr, int x, int pos) {
        if (pos < 0 || pos > arr.length) {
            return arr.clone();
        }

        int[] result = new int[arr.length + 1];

        System.arraycopy(arr, 0, result, 0, pos);

        result[pos] = x;

        System.arraycopy(arr, pos, result, pos + 1, arr.length - pos);

        return result;
    }


    public void reverse(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
    }


    public int[] concat(int[] arr1, int[] arr2) {
        int[] result = new int[arr1.length + arr2.length];

        System.arraycopy(arr1, 0, result, 0, arr1.length);
        System.arraycopy(arr2, 0, result, arr1.length, arr2.length);

        return result;
    }


    public int[] deleteNegative(int[] arr) {
        // Считаем количество неотрицательных элементов
        int count = 0;
        for (int num : arr) {
            if (num >= 0) {
                count++;
            }
        }

        int[] result = new int[count];
        int index = 0;

        for (int num : arr) {
            if (num >= 0) {
                result[index++] = num;
            }
        }

        return result;
    }

    public static int getValidInt(Scanner input, int min, int max) {
        while (true) {
            try {
                int value = input.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("Введите число от %d до %d: ", min, max);
            } catch (Exception e) {
                System.out.print("Введите целое число: ");
                input.next(); // очистка неверного ввода
            }
        }
    }

    public static int getValidInt(Scanner input) {
        while (true) {
            try {
                return input.nextInt();
            } catch (Exception e) {
                System.out.print("Введите целое число: ");
                input.next();
            }
        }
    }

    public static int getPositiveInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = input.nextInt();
                if (value > 0) {
                    return value;
                }
                System.out.println("Число должно быть положительным!");
            } catch (Exception e) {
                System.out.print("Введите целое число: ");
                input.next();
            }
        }
    }

    public static int getNonNegativeInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = input.nextInt();
                if (value >= 0) {
                    return value;
                }
                System.out.println("Число не должно быть отрицательным!");
            } catch (Exception e) {
                System.out.print("Введите целое число: ");
                input.next();
            }
        }
    }

    public static int getValidPosition(Scanner input, int arrayLength, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int position = input.nextInt();
                if (position >= 0 && position <= arrayLength) {
                    return position;
                }
                System.out.printf("Позиция должна быть от 0 до %d: ", arrayLength);
            } catch (Exception e) {
                System.out.print("Введите целое число: ");
                input.next();
            }
        }
    }

    public static char getValidChar(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String text = input.next();
                if (text.length() == 1) {
                    return text.charAt(0);
                }
                System.out.print("Введите один символ: ");
            } catch (Exception e) {
                System.out.print("Ошибка ввода. Введите символ: ");
                input.next();
            }
        }
    }
}


