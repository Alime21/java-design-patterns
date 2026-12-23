package Proxy.remote;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class GumballMachineClient {
    public void report(String host, int port, String bindingName) throws Exception {
        Registry registry = LocateRegistry.getRegistry(host, port);
        GumballMachineRemote stub = (GumballMachineRemote) registry.lookup(bindingName);

        System.out.println("Gumball Machine: " + stub.getLocation());
        System.out.println("Current inventory: " + stub.getCount() + " gumballs");
        System.out.println("Current state: " + stub.getStateName());
    }
}
