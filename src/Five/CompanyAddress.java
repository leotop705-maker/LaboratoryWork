package Five;

public class CompanyAddress implements Comparable<CompanyAddress> {
    private String country;
    private String city;
    private String street;
    private String house;

    public CompanyAddress(String country, String city, String street, String house) {
        this.country = country;
        this.city = city;
        this.street = street;
        this.house = house;
    }

    public String toKeyString() {
        return country + "|" + city + "|" + street + "|" + house;
    }

    @Override
    public int compareTo(CompanyAddress other) {
        return this.toKeyString().compareTo(other.toKeyString());
    }

    @Override
    public String toString() {
        return country + ", г. " + city + ", ул. " + street + ", д. " + house;
    }
}

