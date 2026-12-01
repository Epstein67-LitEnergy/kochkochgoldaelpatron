package org.example;

public class NoMoneyState implements State {
    @Override
    public void onEnter(ATM atm) {
        System.out.println("В банкомате закончились деньги");
    }

    @Override
    public void insertCard(ATM atm) {
        System.out.println("Банкомат не работает: нет денег");
    }

    @Override
    public void enterPin(ATM atm, String pin) {
        System.out.println("Действие сейчас недоступно");
    }

    @Override
    public void requestMoney(ATM atm, int amount) {
        System.out.println("Действие сейчас недоступно");
    }

    @Override
    public void ejectCard(ATM atm) {
        System.out.println("Действие сейчас недоступно");
    }
}
