

public class Wall {

    private double width;
    private double height;

    // First Constructor
    public Wall() {
        this(0, 0);
    }

    public Wall(double width, double height) {
        // The setter already has if, so you don't need to rewrite it here.
        if (width < 0) {
            this.width = 0;
        }
        else {
            this.width = width;
        }

        if (height < 0) {
            this.height = 0;
        }
        else {
            this.height = height;
        }
    }

    // Methods
    public double getWidth() {
        return this.width;
    }

    public void setWidth(double width) {

        if (width < 0) {
            this.width = 0;
        }
        else {
            this.width = width;
        }
    }

    public double getHeight() {
        return this.height;
    }

    public void setHeight(double height) {

        if (height < 0) {
            this.height = 0;
        }
        else {
            this.height = height;
        }
    }

    // Method GetArea
    public double getArea() {
        return (this.width * this.height);
    }


}