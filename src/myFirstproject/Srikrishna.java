package myFirstproject;

public class Srikrishna {
    public static void main(String[] args) {
        System.out.println("Jai Shri Krishna!");
        // simple demo: create an object and call a method
        Srikrishna sk = new Srikrishna("Krishna", "Gokul");
        sk.showInfo();
    }

    private String name;
    private String place;

    // constructor
    public Srikrishna(String name, String place) {
        this.name = name;
        this.place = place;
    }

    // simple method to display fields
    public void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Place: " + place);
    }
}