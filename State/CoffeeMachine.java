package State;

public class CoffeeMachine {
    private int coffeeCups;

    private final CoffeeMachineState idleState;
    private final CoffeeMachineState coinInsertedState;
    private final CoffeeMachineState outOfCoffeeState;

    private CoffeeMachineState currentState;

    public CoffeeMachine(int coffeeCups) {
        this.coffeeCups = coffeeCups;

        this.idleState = new IdleState(this);
        this.coinInsertedState = new CoinInsertedState(this);
        this.outOfCoffeeState = new OutOfCoffeeState(this);

        if (coffeeCups > 0) {
            this.currentState = idleState;
        } else {
            this.currentState = outOfCoffeeState;
        }
    }

    public void insertCoin() {
        currentState.insertCoin();
    }

    public void selectCoffee() {
        currentState.selectCoffee();
    }

    public void refill(int cups) {
        currentState.refill(cups);
    }

    public void setState(CoffeeMachineState state) {
        this.currentState = state;
    }

    public void decreaseCup() {
        if (coffeeCups > 0) {
            coffeeCups--;
        }
    }

    public void addCups(int cups) {
        coffeeCups += cups;
    }

    public int getCoffeeCups() {
        return coffeeCups;
    }

    public CoffeeMachineState getIdleState() {
        return idleState;
    }

    public CoffeeMachineState getCoinInsertedState() {
        return coinInsertedState;
    }

    public CoffeeMachineState getOutOfCoffeState() {
        return outOfCoffeeState;
    }
}
