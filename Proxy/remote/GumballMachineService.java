package Proxy.remote;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class GumballMachineService extends UnicastRemoteObject implements GumballMachineRemote {
    private final String location;
    private int count;
    private String stateName;

    public GumballMachineService(String location, int count) throws RemoteException {
        super();
        this.location = location;
        this.count = count;
        this.stateName = count > 0 ? "no_quarte" : "sold_out";
    }

    @Override public int getCount() { return count;}
    @Override public String getLocation() { return location;}
    @Override public String getStateName() { return stateName;} 
} 
