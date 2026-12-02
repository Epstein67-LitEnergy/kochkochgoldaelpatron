package org.example;

public class HasMoneyState implements State {
    @Override
    public State requestMoney(ATM atm, int amount) {
        if (amount <= 0) {
            System.out.println("Сумма должна быть больше нуля");
            return this;
        }
        if (amount > atm.getCash()) {
            System.out.println("Недостаточно денег. Доступно: " + atm.getCash());
            return this;
        }
        return new DispensingState(amount);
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
    public State enterPin(ATM atm, String pin) {
        System.out.println("Действие сейчас недоступно");
        return this;
    }

    @Override
    public State onEnter(ATM atm) {
        return this;
    }
}
