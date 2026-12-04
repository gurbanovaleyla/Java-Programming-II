public class LiteracyRate {
    private String country;
    private int year;
    private String gender;
    private double literacyPercentage;

    public LiteracyRate(String country, int year, String gender, double literacyPercentage) {
        this.country = country;
        this.year = year;
        this.gender = gender;
        this.literacyPercentage = literacyPercentage;
    }

    public String getCountry() {
        return country;
    }

    public int getYear() {
        return year;
    }

    public String getGender() {
        return gender;
    }

    public double getLiteracyPercentage() {
        return literacyPercentage;
    }

    @Override
    public String toString() {
        return this.country + " (" + this.year + "), " + this.gender + ", " + this.literacyPercentage;
    }

    

}
