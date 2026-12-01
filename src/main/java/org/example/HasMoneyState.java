package org.example;

public class HasMoneyState implements State {
    @Override
    public void requestMoney(ATM atm, int amount) {
        if (amount <= 0) {
            System.out.println("Сумма должна быть больше нуля");
        } else if (amount > atm.getCash()) {
            System.out.println("Недостаточно денег. Доступно: " + atm.getCash());
        } else {
            atm.setState(new DispensingState(amount));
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
    public void enterPin(ATM atm, String pin) {
        System.out.println("Действие сейчас недоступно");
    }

    @Override
    public void onEnter(ATM atm) {

    }
}
