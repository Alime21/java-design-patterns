package State;

public class IdleState implements CoffeeMachineState {
    private final CoffeeMachine machine;

    public IdleState(CoffeeMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertCoin() {
        system.out.println("Coin inserted. Transitioning to HasCoinState.");
        machine.setState(machine.getCoinInsertedState());
    }

    @Override
    public void selectCoffee() {
        system.out.println("Please insert a coin first.");
    }
    
    @Override
    public void refill(int cups) {
        system.out.println("Refilling coffee cups.");
        machine.addCups(cups);
    }
} 
