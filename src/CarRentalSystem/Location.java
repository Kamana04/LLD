package CarRentalSystem;

/*Just a plain POJO (Plain Old Java Object) representing an address.
No getters/setters — fields are package-private,
so they're only directly accessible within the same package.
Used to describe where a Store is physically located.*/
public class Location {
    int buildingNo;
    String area;
    String city;
    String state;
    String country;
    int pincode;

    public Location(int buildingNo, String area, String city, String country, String state, int pincode) {
        this.buildingNo = buildingNo;
        this.area = area;
        this.city = city;
        this.country = country;
        this.state = state;
        this.pincode = pincode;
    }
}
