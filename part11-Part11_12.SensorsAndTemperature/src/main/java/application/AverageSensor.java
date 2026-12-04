package application;

import java.util.ArrayList;
import java.util.List;

public class AverageSensor implements Sensor {
    private List<Sensor> sensors = new ArrayList<>();
    private List<Integer> readings = new ArrayList<>();

    public void addSensor(Sensor toAdd) {
        sensors.add(toAdd);
    }

    @Override
    public boolean isOn() {
        for (Sensor sensor : sensors) {
            if (!sensor.isOn()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void setOn() {
        for (Sensor sensor : sensors) {
            sensor.setOn();
        }
    }

    @Override
    public void setOff() {
        for (Sensor sensor : sensors) {
            sensor.setOff();
        }
    }

    @Override
    public int read() {
        if (!isOn()) {
            throw new IllegalStateException();
        }

        if (sensors.isEmpty()) {
            throw new IllegalStateException();

        }

        int sum = 0;
        for (Sensor sensor : sensors) {
            sum = sum + sensor.read();
        }

        int average = sum / sensors.size();
        readings.add(average);

        return average;
    }

    public List<Integer> readings() {
        return readings;
    }

}
