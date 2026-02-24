package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {
        PhoneManager ph = new PhoneManager();

        // Static/demo data instead of interactive input

        ph.addPhone(new Phone(101, "Galaxy S21", "Samsung", 799.99, 64, "13-04-2003"));
        ph.addPhone(new Phone(102, "iPhone 13", "Apple", 999.99, 12, "13-04-2004"));
        ph.addPhone(new Phone(103, "Pixel 6", "Google", 599.99, 50, "13-04-2005"));
        ph.addPhone(new Phone(104, "OnePlus 9", "OnePlus", 729.99, 48, "23-03-2006"));
        ph.addPhone(new Phone(105, "Xperia 5", "Sony", 899.99, 12, "11-11-2003"));

        ph.displayPhones();

        ph.sortPhonesByCost();
        ph.displayPhones();

        System.out.println();
        ph.sortPhonesByCostDesc();
        ph.displayPhones();

        System.out.println();
        ph.sortPhonesByName();
        ph.displayPhones();

        System.out.println();
        ph.sortdob();
        ph.displayPhones();

        ph.addPhoneMap(new Phone(104, "OnePlus 9", "OnePlus", 729.99, 48, "23-03-2006"));
        ph.addPhoneMap(new Phone(105, "Xperia 5", "Sony", 899.99, 12, "11-11-2003"));
        ph.addPhoneMap(new Phone(106, "Moto G Power", "Motorola", 249.99, 16, "05-06-2002"));
        ph.addPhoneMap(new Phone(107, "Nokia 8.3", "Nokia", 699.99, 64, "15-08-2001"));


    }
}