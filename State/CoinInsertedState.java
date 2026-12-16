package State;

public class CoinInsertedState implements CoffeeMachineState {
    private final CoffeeMachine machine;

    public CoinInsertedState(CoffeeMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Coin already inserted. Please select coffee.");
    }

    @Override
    public void selectCoffee() {
        System.out.println("Dispensing coffee...");
        machine.decreaseCup();

        if (machine.getCoffeeCups() > 0) {
            machine.setState(machine.getIdleState());
        } else {
            System.out.println("Out of coffee! Transitioning to OutOfCoffeeState.");
            machine.setState(machine.getOutOfCoffeeState());
        }
    }

    @Override
    public void refill(int cups) {
        System.out.println("Cannot refill while a coin is inserted. Please select coffee first.");
    }
} 
