package Q2;

public class Main {
    public static void main(String[] args) {

        MovablePoint p = new MovablePoint(0, 0, 2, 3);
        System.out.println("Start: " + p);

        p.moveUp();
        System.out.println("After moveUp: " + p);

        p.moveRight();
        System.out.println("After moveRight: " + p);

        p.moveDown();
        System.out.println("After moveDown: " + p);

        p.moveLeft();
        System.out.println("After moveLeft: " + p);
    }
}