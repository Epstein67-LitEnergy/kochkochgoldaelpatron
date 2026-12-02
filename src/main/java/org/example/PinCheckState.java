package org.example;

public class PinCheckState implements State {
    private int attempts = 3;

    @Override
    public State enterPin(ATM atm, String pin) {
        if (atm.isPinCorrect(pin)) {
            System.out.println("Пинкод верный");
            return new HasMoneyState();
        }
        if (--attempts > 0) {
            System.out.println("Неверный пинкод. Осталось попыток: " + attempts);
            return this;
        }
        System.out.println("Попытки закончились");
        return ejectCard();
    }

    @Override
    public State ejectCard() {
        System.out.println("Заберите карту");
        return new IdleState();
    }

    @Override
    public State insertCard() {
        System.out.println("Действие сейчас недоступно");
        return this;
    }

    @Override
    public State requestMoney(ATM atm, int amount) {
        System.out.println("Действие сейчас недоступно");
        return this;
    }

    @Override
    public State onEnter(ATM atm) {
        return this;
    }
}