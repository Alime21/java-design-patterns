package State;

public class OutOfCoffeeState implements CoffeeMachineState {
    private final CoffeeMachine machine;
    
    public OutOfCoffeeState(CoffeeMachine machine) {
        this.machine = machine;
    }
    
    @Override
    public void insertCoin() {
        System.out.println("Cannot insert coin. The machine is out of coffee.");
    }

    @Override
    public void selectCoffee() {
        System.out.println("Cannot select coffee. The machine is out of coffee.");
    }

    @Override
    public void refill(int cups) {
        if (cups > 0) {
            machine.addCups(cups);
            System.out.println("Refilled " + cups + " cups of coffee. Transitioning to IdleState.");
            machine.setState(machine.getIdleState());
        }
    }
 }
