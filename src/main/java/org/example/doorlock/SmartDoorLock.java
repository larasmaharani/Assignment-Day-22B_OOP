package org.example.doorlock;

public class SmartDoorLock {
//    Atribut
    private String pinCode;
    private boolean isLocked;
    private int failedAttempts;
    private boolean isBlocked;

    private  boolean isValidPin(String pin) {
        if (pin == null || pin.length() != 4) {
            return false;
        }
        for (int i = 0; i < pin.length(); i++) {
            if (!Character.isDigit(pin.charAt(i))) {
                return false;
            }
        }
        return true;
    }

//    Constructor
    public SmartDoorLock(String pinCode) {
        if (isValidPin(pinCode)) {
            this.pinCode = pinCode;
        } else {
            this.pinCode = "0000";
        }
        this.isLocked = true;
        this.failedAttempts = 0;
        this.isBlocked = false;
    }

//    Getter
    public boolean isLocked() {
        return isLocked;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

//    Unlocked Method
    public  boolean unlock(String pin) {
        if (isBlocked == true) {
            return false;
        }

        if (pin != null && pin.equals(pinCode)) {
            isLocked = false;
            failedAttempts = 0;
            return true;
        }
        failedAttempts++;

        if (failedAttempts >= 3) {
            isBlocked = true;
        }
        return false;
    }

//    Lock Method
    public void lock() {
        isLocked = true;
    }

//    Change Pin Method
    public boolean changePin(String oldPin, String newPin) {
        if (isBlocked) {
            return false;
        }
        if (isLocked) {
            return false;
        }
        if (oldPin == null || !oldPin.equals(pinCode)) {
            return false;
        }
        if (!isValidPin(newPin)) {
            return false;
        }
        pinCode = newPin;
        return true;
    }

//    Reset Lock Method
    public boolean resetLock(String adminKey) {
        if ("ADMIN123".equals(adminKey)) {
            isBlocked = false;
            failedAttempts = 0;
            isLocked = true;
            return true;
        }
        return false;
    }
}
