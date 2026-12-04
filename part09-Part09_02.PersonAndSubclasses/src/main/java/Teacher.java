public class Teacher extends Person {
    private int salary;

    public Teacher(String fullname, String address, int salary) {
        super(fullname, address);
        this.salary = salary;
    }

    @Override
    public String toString() {
        return super.toString() + "\n  salary " + this.salary + " euro/month";
    }
}
