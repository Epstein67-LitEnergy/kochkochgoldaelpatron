package org.example;

public class NoMoneyState implements State {
    @Override
    public State onEnter(ATM atm) {
        System.out.println("В банкомате закончились деньги");
        return this;
    }

    @Override
    public State insertCard() {
        System.out.println("Банкомат не работает: нет денег");
        return this;
    }

    @Override
    public State enterPin(ATM atm, String pin) {
        System.out.println("Действие сейчас недоступно");
        return this;
    }

    @Override
    public State requestMoney(ATM atm, int amount) {
        System.out.println("Действие сейчас недоступно");
        return this;
    }

    @Override
    public State ejectCard() {
        System.out.println("Действие сейчас недоступно");
        return this;
    }
}