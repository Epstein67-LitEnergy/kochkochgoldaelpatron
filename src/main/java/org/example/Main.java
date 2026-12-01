package org.example;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {

        System.setOut(new PrintStream(
                new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));

        ATM atm = new ATM(1000, "1234");

        atm.requestMoney(100);
        atm.insertCard();
        atm.enterPin("0000");
        atm.enterPin("1234");
        atm.requestMoney(5000);
        atm.requestMoney(400);

        atm.insertCard();
        atm.enterPin("1234");
        atm.requestMoney(600);

        atm.insertCard();
    }
}

