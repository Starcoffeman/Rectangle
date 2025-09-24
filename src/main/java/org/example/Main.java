package org.example;


public class Main {
    public static void main(String[] args) {
        System.out.println("Старт");
        Rectangle rectangle1 = new Rectangle(4, 40);
        Rectangle rectangle2 = new Rectangle(3.5, 35.9);

        System.out.println("Прямоугольник 1:");
        displayRectangleInfo(rectangle1);

        System.out.println("Прямоугольник 2:");
        displayRectangleInfo(rectangle2);

        System.out.println("Демонстрация работы сеттеров:");
        Rectangle customRectangle = new Rectangle();
        customRectangle.setWidth(10.5);
        customRectangle.setHeight(20.3);
        displayRectangleInfo(customRectangle);

        System.out.println("Демонстрация toString():");
        System.out.println("rectangle1: " + rectangle1);
        System.out.println("rectangle2: " + rectangle2);
    }

    private static void displayRectangleInfo(Rectangle rectangle) {
        System.out.printf("Ширина: %.2f%n", rectangle.getWidth());
        System.out.printf("Высота: %.2f%n", rectangle.getHeight());
        System.out.printf("Площадь: %.2f%n", rectangle.getArea());
        System.out.printf("Периметр: %.2f%n\n", rectangle.getPerimeter());
    }
}