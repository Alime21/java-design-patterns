package State;

public class Main {
    public static void main(String[] args) {
        CoffeeMachine machine = new CoffeeMachine(2);

        // 1. coffee: Idle -> CoinInserted -> Idle (1 cup left)
        machine.insertCoin();
        machine.selectCoffee();

        // para atmadan kahve seçme denemesi Idle durumda kalır
        machine.selectCoffee();

        // 2. coffee: Idle -> CoinInserted -> OutOfCoffee (0 cups left)
        machine.insertCoin();
        machine.selectCoffee();

        // kahve bitmişken para atma denemesi
        machine.insertCoin();

        // dolum yapıp tekrar çalışır hale getirme
        machine.refill(2);
        machine.insertCoin();
        machine.selectCoffee();
    }
    
}
