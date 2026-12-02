package org.example;

public class ATM {
    private final String correctPin;
    private int cash;
    private State state;

    public ATM(int cash, String correctPin) {
        this.cash = cash;
        this.correctPin = correctPin;
        setState(cash > 0 ? new IdleState() : new NoMoneyState());
    }

    public void insertCard() { setState(state.insertCard()); }
    public void enterPin(String pin) { setState(state.enterPin(this, pin)); }
    public void requestMoney(int amount) { setState(state.requestMoney(this, amount)); }
    public void ejectCard() { setState(state.ejectCard()); }

    void setState(State newState) {
        if (newState == state) {
            return;
        }
        state = newState;
        state.onEnter(this);
    }

    boolean isPinCorrect(String pin) { return correctPin.equals(pin); }
    int getCash() { return cash; }
    void withdraw(int amount) { cash -= amount; }
}