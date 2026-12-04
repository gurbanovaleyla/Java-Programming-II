public class Person {
    private String fullname;
    private String address;

        public Person(String fullname, String address) {
            this.fullname = fullname;
            this.address = address;
        }

        

        public String getFullname() {
            return fullname;
        }



        public String getAddress() {
            return address;
        }



        @Override 
        public String toString() {
            return this.fullname + "\n  " + this.address;
        }
}
