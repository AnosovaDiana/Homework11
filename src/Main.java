import java.time.LocalDate;

public class Main {

    public static void checkYear(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    public static void recommendClientOS(int clientOS, int deviceYear) {
        int currentYear = LocalDate.now().getYear();
        if (deviceYear > currentYear) {
            System.out.println("Ошибка. Проверьте данные");
            return;
        }
        if (clientOS == 0 && deviceYear < 2015) {
            System.out.println("Установите облегчённую версию для IOS по ссылке");
        } else if (clientOS == 0 && deviceYear >= 2015) {
            System.out.println("Установите приложение для IOS по ссылке");
        } else if (clientOS == 1 && deviceYear < 2015) {
            System.out.println("Установите облегчённую версию приложения для Android по ссылке");
        } else if (clientOS == 1 && deviceYear >= 2015) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Ошибка");
        }
    }

    public static int calculateDeliveryDays(int deliveryDistance) {
        int days = 0;
        if (deliveryDistance <= 20) {
            days = 1;
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            days = 2;
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            days = 3;
        }
        return days;
    }

    public static void main(String[] args) {
        System.out.println("\n\tTask 1\n");
        checkYear(2021);
        System.out.println("\n\tTask 2\n");
        int clientOS = 1;
        int deviceYear = 2018;
        recommendClientOS(clientOS, deviceYear);
        System.out.println("\n\tTask 3\n");
        int days = calculateDeliveryDays(95);
        if (days != 0) {
            System.out.println("Потребуется дней: " + days);
        } else {
            System.out.println("Доставки нет");
        }
    }
}


