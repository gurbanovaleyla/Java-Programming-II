import java.util.ArrayList;
import java.util.HashMap;

public class VehicleRegistry {
    private HashMap<LicensePlate, String> licensePlateSet;

    public VehicleRegistry() {
        this.licensePlateSet = new HashMap<>();
    }

    public boolean add(LicensePlate licensePlate, String owner) {
        if (licensePlateSet.containsKey(licensePlate)) {
            return false;
        }
        licensePlateSet.put(licensePlate, owner);
        return true;
    }

    public String get(LicensePlate licensePlate) {
        if (licensePlateSet.containsKey(licensePlate)) {
            return licensePlateSet.get(licensePlate);
        }
        return null;
    }

    public boolean remove(LicensePlate licensePlate) {
        if (!(licensePlateSet.containsKey(licensePlate))) {
            return false;
        }
        licensePlateSet.remove(licensePlate);
        return true;
    }

    public void printLicensePlates() {
        for (LicensePlate license : licensePlateSet.keySet()) {
            System.out.println(license);
        }
    }

    public void printOwners() {
        ArrayList<String> owners = new ArrayList<>();
        for (String owner : licensePlateSet.values()) {
            if (!(owners.contains(owner))) {
                owners.add(owner);
                System.out.println(owner);

            }

        }
    }

}
