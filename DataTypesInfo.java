package com.algorithmization.practice2;

import java.util.Scanner;

class DataTypesInfo {

    public static void main(String[] args) {
        showPrimitiveTypes();

        Scanner input = new Scanner(System.in);

        System.out.print("Введите число (в виде строки), чтобы преобразовать его в int: ");
        String textNumber = input.nextLine();
        int number = Integer.valueOf(textNumber);
        System.out.println("Результат преобразования: " + number);
        System.out.println();

        System.out.print("Введите значение для byte: ");
        byte b = Byte.valueOf(input.nextLine());
        System.out.println("byte = " + b);
        System.out.println();

        System.out.print("Введите значение для short: ");
        short sh = Short.valueOf(input.nextLine());
        System.out.println("short = " + sh);
        System.out.println();

        System.out.print("Введите значение для int: ");
        int integerValue = Integer.valueOf(input.nextLine());
        System.out.println("int = " + integerValue);
        System.out.println();

        System.out.print("Введите значение для long: ");
        long lng = Long.valueOf(input.nextLine());
        System.out.println("long = " + lng);
        System.out.println();

        System.out.print("Введите значение для float: ");
        float fl = Float.valueOf(input.nextLine());
        System.out.println("float = " + fl);
        System.out.println();

        System.out.print("Введите значение для double: ");
        double dbl = Double.valueOf(input.nextLine());
        System.out.println("double = " + dbl);

        input.close();
    }

    private static void showPrimitiveTypes() {
        System.out.println("Информация о примитивных типах Java:\n");

        printType("byte", Byte.SIZE, Byte.MIN_VALUE, Byte.MAX_VALUE);
        printType("short", Short.SIZE, Short.MIN_VALUE, Short.MAX_VALUE);
        printType("int", Integer.SIZE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        printType("long", Long.SIZE, Long.MIN_VALUE, Long.MAX_VALUE);
        printType("float", Float.SIZE, Float.MIN_VALUE, Float.MAX_VALUE);
        printType("double", Double.SIZE, Double.MIN_VALUE, Double.MAX_VALUE);

        System.out.println("char:");
        System.out.println("  Размер: " + Character.SIZE + " бит");
        System.out.println("  Диапазон: от " + (int) Character.MIN_VALUE + " до " + (int) Character.MAX_VALUE);
        System.out.println();

        System.out.println("boolean:");
        System.out.println("  Размер: зависит от реализации JVM");
        System.out.println("  Возможные значения: true / false");
        System.out.println();
    }

    private static void printType(String name, int bits, Number min, Number max) {
        System.out.println(name + ":");
        System.out.println("  Размер: " + bits + " бит");
        System.out.println("  Минимум: " + min);
        System.out.println("  Максимум: " + max);
        System.out.println();
    }
}
