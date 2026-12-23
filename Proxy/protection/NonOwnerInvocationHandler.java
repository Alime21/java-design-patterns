package Proxy.protection;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class NonOwnerInvocationHandler implements InvocationHandler {
    private final PersonBean person;

    public NonOwnerInvocationHandler(PersonBean person) {
        this.person = person;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        try {
            String name = method.getName();
            if (name.startsWith("get") || "setHotOrNotRating".equals(name)) {
                return method.invoke(person, args);
            } else if (name.startsWith("set")) {
                throw new IllegalAccessException("Cannot edit another user's profile.");
            }
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        }
        return null;
    }
    
}
