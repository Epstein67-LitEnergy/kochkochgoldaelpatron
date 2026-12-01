package org.example;

public class IdleState implements State {
    @Override
    public void insertCard(ATM atm) {
        System.out.println("Карта принята. Введите пинкод");
        atm.setState(new PinCheckState());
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

    @Override
    public void onEnter(ATM atm) {

    }
}
