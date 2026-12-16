package State;

public interface CoffeeMachineState {
    void insertCoin();
    void selectCoffee();
    void refill(int cups);
}
