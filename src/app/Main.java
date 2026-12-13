package app;

import phones.BasicPhone;
import phones.CallCapable;
import phones.EcoPhone;
import phones.Phone;
import phones.PhotoCapable;

public class Main {

    public static int countCalls(CallCapable[] devices) {
        int successCount = 0;
        for (CallCapable device : devices) {
            if (device.makeCall()) {
                successCount++;
            }
        }
        return successCount;
    }

    public static int countPhotos(PhotoCapable[] devices) {
        int successCount = 0;
        for (PhotoCapable device : devices) {
            if (device.takePhoto()) {
                successCount++;
            }
        }
        return successCount;
    }

    public static void main(String[] args) {
        // 1. Создание двух телефонов и вывод информации
        BasicPhone basic = new BasicPhone("Basic X1", 35);
        EcoPhone eco = new EcoPhone("Eco Lite", 20);

        basic.printInfo();
        basic.printFeatures();
        System.out.println("Текущий заряд: " + basic.getBattery() + "%");

        System.out.println();

        eco.printInfo();
        eco.printFeatures();
        System.out.println("Текущий заряд: " + eco.getBattery() + "%");

        // 2. Работа с одним объектом через разные типы ссылок
        System.out.println("\n--- Разные ссылки на один BasicPhone ---");
        Phone phoneRef = basic;
        CallCapable callRef = basic;
        PhotoCapable photoRef = basic;

        System.out.println("Звонок через CallCapable: " + callRef.makeCall());
        System.out.println("Фото через PhotoCapable: " + photoRef.takePhoto());
        System.out.println("Заряд через Phone: " + phoneRef.getBattery() + "%");

        // 3. Массивы интерфейсов и общие статические методы
        System.out.println("\n--- Массовые действия ---");
        CallCapable[] callers = {basic, eco};
        PhotoCapable[] photographers = {basic, eco};

        int successfulCalls = countCalls(callers);
        int successfulPhotos = countPhotos(photographers);

        System.out.println("Успешных звонков: " + successfulCalls);
        System.out.println("Успешных фото: " + successfulPhotos);
        System.out.println("Заряд " + basic.getModel() + ": " + basic.getBattery() + "%");
        System.out.println("Заряд " + eco.getModel() + ": " + eco.getBattery() + "%");

        // 4. Проверка разрядки до отказа
        System.out.println("\n--- Разрядка до отказа ---");
        while (basic.makeCall() || basic.takePhoto()) {
            System.out.println(basic.getModel() + " выполнил действие, заряд: " + basic.getBattery() + "%");
        }
        int batteryBeforeFailed = basic.getBattery();
        System.out.println("Попытка звонка при низком заряде: " + basic.makeCall());
        System.out.println("Попытка фото при низком заряде: " + basic.takePhoto());
        System.out.println("Заряд до отказов: " + batteryBeforeFailed + "%, после: " + basic.getBattery() + "%");

        while (eco.makeCall() || eco.takePhoto()) {
            System.out.println(eco.getModel() + " выполнил действие, заряд: " + eco.getBattery() + "%");
        }
        int ecoBatteryBeforeFailed = eco.getBattery();
        System.out.println("Попытка звонка у Eco при низком заряде: " + eco.makeCall());
        System.out.println("Попытка фото у Eco при низком заряде: " + eco.takePhoto());
        System.out.println("Заряд Eco до отказов: " + ecoBatteryBeforeFailed + "%, после: " + eco.getBattery() + "%");

        // 5. Зарядка, повтор действий и проверка потолка 100%
        System.out.println("\n--- Зарядка и проверка максимума 100% ---");
        basic.charge(50);
        eco.charge(40);
        System.out.println("Звонок после зарядки (Basic): " + basic.makeCall() + ", заряд: " + basic.getBattery() + "%");
        System.out.println("Фото после зарядки (Eco): " + eco.takePhoto() + ", заряд: " + eco.getBattery() + "%");

        basic.charge(500);
        eco.charge(250);
        System.out.println("Заряд Basic после попытки зарядить на +500: " + basic.getBattery() + "%");
        System.out.println("Заряд Eco после попытки зарядить на +250: " + eco.getBattery() + "%");
    }
}