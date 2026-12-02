package org.example;

public interface State {
    State insertCard();
    State enterPin(ATM atm, String pin);
    State requestMoney(ATM atm, int amount);
    State ejectCard();

    void onEnter(ATM atm);
}
