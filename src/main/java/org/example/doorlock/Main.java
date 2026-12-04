package org.example.doorlock;

public class Main {
    public static void main(String[] args) {
        SmartDoorLock lock = new SmartDoorLock("1234");

        System.out.println(lock.unlock("9999"));

        System.out.println(lock.unlock("8888"));

        System.out.println(lock.unlock("7777"));

        System.out.println(lock.unlock("1234"));

        System.out.println(lock.isBlocked());

        System.out.println(lock.resetLock("ADMIN123"));

        System.out.println(lock.unlock("1234"));

        System.out.println(lock.changePin("1234", "5678"));
    }
}
