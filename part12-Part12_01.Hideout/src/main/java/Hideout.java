
import java.util.ArrayList;

public class Hideout<T> {
    private T hideOut;

    public Hideout() {

    }

    public void putIntoHideout(T toHide) {
        hideOut = toHide;
    }

    public T takeFromHideout() {
       if (hideOut == null) {
           return null;
       }
       T tmpObject = hideOut;
       hideOut = null;
       return tmpObject;
    }

    public boolean isInHideout() {
        if (hideOut == null) {
            return false;
        }
        return true;
    }
}
