
package app;

import animals.Animal;
import animals.Cat;
import animals.Dog;

public class Main {
    public static void main(String[] args) {
        Animal[] arr = new Animal[3];
        arr[0] = new Animal("Барсик", 30);
        arr[1] = new Dog("Рекс", 50);
        arr[2] = new Cat("Пушок");

        for (int i = 0; i < arr.length; i++) {
            Animal a = arr[i];
            a.printInfo();
            a.makeSound();

            int count = 0;
            while (a.play()) {
                count++;
            }

            a.feed(25);
            a.rest();

            System.out.println("Игр сыграно: " + count);
            a.printInfo();
            System.out.println("===");
        }

        // доп проверки
        Animal zver = new Animal("Тестовый", 90);
        zver.feed(25);
        System.out.println("Больше 100 (должно быть 100): " + zver.getEnergy());

        zver.feed(-10);
        zver.feed(0);
        System.out.println("После -10 и 0 (должно быть 100): " + zver.getEnergy());

        Dog d1 = new Dog("Тузик", 20);
        System.out.println("1 игра: " + d1.play() + ", энергия: " + d1.getEnergy());
        System.out.println("2 игра: " + d1.play() + ", энергия: " + d1.getEnergy());

        Dog d2 = new Dog("Дружок", 60);
        d1.feed(30);
        System.out.println("d1: " + d1.getEnergy() + ", d2 (должно быть 60): " + d2.getEnergy());
    }
}