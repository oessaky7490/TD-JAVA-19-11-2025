package exercice2;

public class Rectangle {
    private double width;
    private double height;

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setWidth(double w) {
        if (w < 0) throw new IllegalArgumentException("Largeur négative !");
        this.width = w;
    }

    public void setHeight(double h) {
        if (h < 0) throw new IllegalArgumentException("Hauteur négative !");
        this.height = h;
    }

    public double area() {
        return width * height;
    }
}
