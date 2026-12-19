

public class Location {

    private String name;
    private String type;

    public Location(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public void displayDetails() {
        System.out.println("Location Name: " + name);

        if (type.equalsIgnoreCase("H")) {
            System.out.println("Type: Hospital");
        } else {
            System.out.println("Type: Normal Location");
        }
    }
}

