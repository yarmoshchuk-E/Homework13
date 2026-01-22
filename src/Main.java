//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static boolean checkYearLeap(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0) {
            return true;
        }
        return false;
    }

    public static String recomendUserApplication(int clientOS, int clientDeviceYear) {
        if (clientOS == 1 && clientDeviceYear < 2015) {
            return "Установите облегченную версию приложения для Android по ссылке.";
        } else if (clientOS == 1 && clientDeviceYear >= 2015) {
            return "Установите полную версию приложения для Android по ссылке.";
        } else if (clientOS == 0 && clientDeviceYear < 2015) {
            return "Установите облегченную версию приложения для iOS по ссылке.";
        } else {
            return "Установите полную версию приложения для iOS по ссылке.";
        }
    }

    public static int calculateDeliveryTime(int deliveryDistance) {
        int deliveryTime = 1;
        if (deliveryDistance > 0 && deliveryDistance <= 20) {
            return deliveryTime;
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            return deliveryTime + 1;
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            return deliveryTime + 2;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println("Задача_1");
        int year = 2021;
        boolean lapYear = checkYearLeap(year);
        if (lapYear) {
            System.out.println(year + " год - високосный год.");
        } else {
            System.out.println(year + " год - не високосный год.");
        }

        System.out.println("Задача_2");
        int clientOS = 1;
        int clientDeviceYear = 2021;
        String recomend = recomendUserApplication(clientOS, clientDeviceYear);
        System.out.println(recomend);

        System.out.println("Задача_3");
        int deliveryDistance = 95;
        int deliveryTime = calculateDeliveryTime(deliveryDistance);
        if (deliveryTime > 0) {
            System.out.println("Потребуется дней: " + deliveryTime);
        } else {
            System.out.println("Извините, доставка невозможна.");
        }
    }
}