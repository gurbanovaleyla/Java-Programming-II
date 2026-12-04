
import java.util.ArrayList;

public class ChangeHistory {
    private ArrayList<Double> changeHistory;

    public ChangeHistory() {
        this.changeHistory = new ArrayList<>();
    }

    public void add(double status) {
        changeHistory.add(status);
    }

    public void clear() {
        changeHistory.clear();
    }

    @Override
    public String toString() {
        return changeHistory.toString();
    }

    public double maxValue() {
        if (changeHistory.size() == 0) {
            return 0.0;
        }
        double maxHistoryValue = changeHistory.get(0);
        for (Double history : changeHistory) {
            if (history > maxHistoryValue) {
                maxHistoryValue = history;
            }
        }
        return maxHistoryValue;
    }

    public double minValue() {
        if (changeHistory.size() == 0) {
            return 0.0;
        }
        double minHistoryValue = changeHistory.get(0);
        for (Double history : changeHistory) {
            if (history < minHistoryValue) {
                minHistoryValue = history;
            }
        }
        return minHistoryValue;
    }

    public double average() {
        if (changeHistory.size() == 0) {
            return 0.0;
        }
        double totalHistoryValues = 0;
        double totalValueCount = 0;
        for (Double history : changeHistory) {
            totalHistoryValues += history;
            totalValueCount ++;
        }
        return (double) totalHistoryValues / totalValueCount;
    }
}
