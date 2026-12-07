public class Main
{
    public static void main(String[] args)
    {
        shape s1 = new shape();
        shape s2 = new shape("red", false);
        System.out.println(s1);
        System.out.println(s2);

        System.out.println("Color: " + s1.getColor());
        System.out.println("Filled: " + s1.isFilled());

        s1.setColor("blue");
        s1.setFilled(false);
        System.out.println(s1);

        Square sq = new Square(4.0, "green", true);
        System.out.println(sq);
        System.out.println("Area: " + sq.getArea());
        System.out.println("Perimeter: " + sq.getPerimeter());
    }
}
