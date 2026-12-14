package abstraction;

public abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    // Toute forme a une aire, mais seule la forme concrète sait la calculer.
    public abstract double area();

    public String getDetails() {
        return name + " (" + this.getClass().getSimpleName() + ") - Area: " + area();
    }
}
