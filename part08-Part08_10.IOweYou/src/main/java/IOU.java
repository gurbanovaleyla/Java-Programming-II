
import java.util.HashMap;

public class IOU {
    private HashMap<String, Double> iOweTo;

    public IOU() {
        this.iOweTo = new HashMap<>();
    }

    public void setSum(String toWhom, double amount) {
        iOweTo.put(toWhom, amount);
    }

    public double howMuchDoIOweTo(String toWhom) {
        if (!iOweTo.containsKey(toWhom)) {
            return 0;
        }

        return iOweTo.get(toWhom);
    }
}
