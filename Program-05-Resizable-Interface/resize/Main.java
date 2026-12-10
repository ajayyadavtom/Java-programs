package resize;

interface Resizable {
    void resizeWidth(int width);

    void resizeHeight(int height);
}

class Rectangle implements Resizable {
    private int width;
    private int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void resizeWidth(int width) {
        this.width = width;
    }

    @Override
    public void resizeHeight(int height) {
        this.height = height;
    }

    void display() {
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 20);

        System.out.println("Original Rectangle:");
        r.display();

        r.resizeWidth(30);
        r.resizeHeight(40);

        System.out.println("\nAfter Resizing:");
        r.display();
    }
}
