package Q1;

public class Main {
    public static void main(String[] args) {

        Book b1 = new Book("The Beginning and the End.", 100, "Ibn Kathir");
        Movie m1 = new Movie("The Watchful Eyes", 120, "Robert Grasmere");

        // Book
        System.out.println("Book: " + b1.getName());
        System.out.println("The price: " + b1.getPrice());
        System.out.println("The Author: " + b1.getAuthor());
        System.out.println("The book price after the discount: " + b1.getDiscount());

        System.out.println("=========================================================");

        // Movie
        System.out.println("Movie : " + m1.getName());
        System.out.println("The price: " + m1.getPrice());
        System.out.println("The director : " + m1.getDirector());
        System.out.println("The movie price after the discount: " + m1.getDiscount());
    }
}