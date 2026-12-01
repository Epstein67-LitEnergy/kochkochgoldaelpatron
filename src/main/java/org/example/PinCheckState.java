package org.example;

public class PinCheckState implements State {
    private int attempts = 3;

    @Override
    public void enterPin(ATM atm, String pin) {
        if (atm.isPinCorrect(pin)) {
            System.out.println("Пинкод верный");
            atm.setState(new HasMoneyState());
        } else if (--attempts > 0) {
            System.out.println("Неверный пинкод. Осталось попыток: " + attempts);
        } else {
            System.out.println("Попытки закончились");
            ejectCard(atm);
        }
    }

    @Override
    public void ejectCard(ATM atm) {
        System.out.println("Заберите карту");
        atm.setState(new IdleState());
    }

    @Override
    public void insertCard(ATM atm) {
        System.out.println("Действие сейчас недоступно");
    }

    @Override
    public void requestMoney(ATM atm, int amount) {
        System.out.println("Действие сейчас недоступно");
    }

    @Override
    public void onEnter(ATM atm) {
    }
}