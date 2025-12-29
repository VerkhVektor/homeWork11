import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws Exception {
        findVisYear(1994);
        chooseVersion((byte)0, 2024);
        System.out.println("Потребуется дней: " + calculateDeliveryDays(99));
    }

    static void findVisYear (int year){
        boolean visYear = (year % 4 == 0 && year % 100 !=0) || (year % 400 == 0) && year > 1584;
        if (visYear) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }
    }

    static void chooseVersion (byte clientOs, int clientDeviceYear ){
        int currentYear = LocalDate.now().getYear();
        if (clientDeviceYear < currentYear && clientOs == 0) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientDeviceYear >= currentYear && clientOs == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientDeviceYear < currentYear && clientOs == 1) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientDeviceYear >= currentYear && clientOs == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Ошибка, вы ввели неверное значение");
        }
    }

    static int calculateDeliveryDays (int distance )throws Exception {
        if (distance <= 20) {
            return 1;
        } else if (distance >= 20 && distance < 60) {
            return 2;
        } else if (distance >= 60 && distance < 100) {
            return 3;
        } else {
            throw new Exception("Свыше 100 км нет доставки!");
        }
    }



}