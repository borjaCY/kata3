package software.ulpgc.katas.adapters;

public class UserDto {
    public String gender;
    public Picture picture;
    public Name name;
    public Location location;
    public String email;
    public Dob dob;

    public static class Name {
        public String title;
        public String first;
        public String last;
    }

    public static class Location {
        public Street street;
        public String city;
        public String state;
        public String country;
        public String postcode;
        public Coordinates coordinates;

    }

    public static class Street {
        public int number;
        public String name;
    }

    public static class Coordinates {
        public String latitude;
        public String longitude;
    }

    public static class Dob {
        public String date;
        public int age;
    }

    public static class Picture {
        public String large;
        public String medium;
    }
}
