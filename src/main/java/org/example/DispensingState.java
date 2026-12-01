package org.example;

public class DispensingState implements State {
    private final int amount;

    public DispensingState(int amount) {
        this.amount = amount;
    }

    @Override
    public void onEnter(ATM atm) {
        atm.withdraw(amount);
        System.out.println("Выдано: " + amount);
        System.out.println("Заберите карту");
        atm.setState(atm.getCash() > 0 ? new IdleState() : new NoMoneyState());
    }

    @Override
    public void insertCard(ATM atm) {
        System.out.println("Действие сейчас недоступно");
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