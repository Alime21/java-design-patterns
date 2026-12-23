package Proxy.protection;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class OwnerInvocationHandler implements InvocationHandler{
    private final PersonBean person;

    public OwnerInvocationHandler(PersonBean person) {
        this.person = person;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        try {
            String name = method.getName();
            if (name.startsWith("get")) {
                return method.invoke(person, args);
            } else if ("setHotOrNotRating".equals(name)) {
                throw new IllegalAccessException("Owner cannot rate themselves.");
            } else if (name.startsWith("set")) {
                return method.invoke(person, args);
            }
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        }
        return null;
    }
    
}
