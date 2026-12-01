package org.example;

public interface State {
    void insertCard(ATM atm);
    void enterPin(ATM atm, String pin);
    void requestMoney(ATM atm, int amount);
    void ejectCard(ATM atm);

    // Вызывается при входе в состояние
    void onEnter(ATM atm);
}