package org.example;

public class IdleState implements State {
    @Override
    public State insertCard() {
        System.out.println("Карта принята. Введите пинкод");
        return new PinCheckState();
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

    @Override
    public State onEnter(ATM atm) {
        return this;

    }
}